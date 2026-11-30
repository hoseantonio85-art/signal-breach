package signalbreach.core

import kotlin.random.Random

enum class MarkOrigin { SCAN, QUARANTINE }
enum class SafeZone { CLASSIC, INSET_3X3 }

data class Cell(
    val row: Int, val col: Int,
    val mine: Boolean = false, val revealed: Boolean = false,
    val quarantined: Boolean = false, val markOrigin: MarkOrigin? = null,
    val adjacent: Int = 0, val exploded: Boolean = false,
)

data class Board(
    val rows: Int, val cols: Int, val mineCount: Int,
    val cells: List<Cell>, val generated: Boolean = false,
) {
    fun index(row: Int, col: Int): Int? =
        if (row in 0 until rows && col in 0 until cols) row * cols + col else null
    fun neighbors(row: Int, col: Int): List<Int> = buildList {
        for (dr in -1..1) for (dc in -1..1) {
            if (dr != 0 || dc != 0) index(row + dr, col + dc)?.let { add(it) }
        }
    }
    val quarantinedCount: Int get() = cells.count { it.quarantined }
    val revealedSafeCount: Int get() = cells.count { it.revealed && !it.mine }
    val safeCellCount: Int get() = rows * cols - mineCount
    val isWon: Boolean get() = revealedSafeCount == safeCellCount
    val explodedCell: Cell? get() = cells.firstOrNull { it.exploded }
}

data class RevealResult(val board: Board, val hitMine: Boolean = false, val revealedDelta: Int = 0)

/** Pure common Kotlin port of the v1 board rules. No Android/iOS APIs or storage. */
object Engine {
    fun createBoard(rows: Int, cols: Int, mineCount: Int): Board {
        require(rows in 2..30 && cols in 2..30 && rows * cols <= 480)
        require(mineCount in 0 until rows * cols)
        return Board(rows, cols, mineCount, List(rows * cols) { Cell(it / cols, it % cols) })
    }

    fun generateBoard(
        board: Board, safeRow: Int, safeCol: Int,
        random: () -> Double = { Random.nextDouble() },
        safeZone: SafeZone = SafeZone.CLASSIC,
    ): Board {
        val safeIndex = requireNotNull(board.index(safeRow, safeCol))
        val protected = mutableSetOf(safeIndex)
        if (safeZone == SafeZone.INSET_3X3 && board.rows >= 3 && board.cols >= 3) {
            val r0 = (safeRow - 1).coerceIn(0, board.rows - 3)
            val c0 = (safeCol - 1).coerceIn(0, board.cols - 3)
            for (r in r0 until r0 + 3) for (c in c0 until c0 + 3) protected.add(r * board.cols + c)
        } else protected.addAll(board.neighbors(safeRow, safeCol))
        var candidates = board.cells.indices.filterNot { it in protected }.toMutableList()
        if (candidates.size < board.mineCount) {
            candidates = board.cells.indices.filterNot { it == safeIndex }.toMutableList()
        }
        // Match v1 Fisher-Yates with injectable random input for parity fixtures.
        for (i in candidates.lastIndex downTo 1) {
            val sample = random()
            require(sample >= 0.0 && sample < 1.0)
            val j = (sample * (i + 1)).toInt()
            val old = candidates[i]
            candidates[i] = candidates[j]
            candidates[j] = old
        }
        val mines = candidates.take(board.mineCount).toSet()
        val cells = board.cells.mapIndexed { i, cell ->
            val mine = i in mines
            cell.copy(mine = mine, adjacent = if (mine) 0 else
                board.neighbors(cell.row, cell.col).count { it in mines }, exploded = false)
        }
        return board.copy(cells = cells, generated = true)
    }

    fun toggleMark(board: Board, row: Int, col: Int, origin: MarkOrigin = MarkOrigin.SCAN): Board {
        val key = board.index(row, col) ?: return board
        val cell = board.cells[key]
        if (cell.revealed) return board
        val updated = if (cell.quarantined && (cell.markOrigin ?: MarkOrigin.SCAN) == origin)
            cell.copy(quarantined = false, markOrigin = null)
        else cell.copy(quarantined = true, markOrigin = origin)
        return board.copy(cells = board.cells.toMutableList().apply { set(key, updated) })
    }

    fun reveal(board: Board, row: Int, col: Int): RevealResult {
        val key = board.index(row, col) ?: return RevealResult(board)
        val target = board.cells[key]
        if (target.revealed || target.quarantined) return RevealResult(board)
        val cells = board.cells.toMutableList()
        if (target.mine) {
            cells[key] = target.copy(revealed = true, exploded = true)
            return RevealResult(board.copy(cells = cells), hitMine = true)
        }
        val queue = ArrayDeque<Int>()
        val visited = mutableSetOf<Int>()
        queue.addLast(key)
        var delta = 0
        while (queue.isNotEmpty()) {
            val i = queue.removeFirst()
            if (!visited.add(i)) continue
            val cell = cells[i]
            if (cell.mine || cell.quarantined || cell.revealed) continue
            cells[i] = cell.copy(revealed = true)
            delta++
            if (cell.adjacent == 0) {
                for (n in board.neighbors(cell.row, cell.col)) {
                    val neighbor = cells[n]
                    if (n !in visited && !neighbor.mine && !neighbor.quarantined && !neighbor.revealed) queue.addLast(n)
                }
            }
        }
        return RevealResult(board.copy(cells = cells), revealedDelta = delta)
    }

    fun chord(board: Board, row: Int, col: Int): RevealResult {
        val key = board.index(row, col) ?: return RevealResult(board)
        val cell = board.cells[key]
        if (!cell.revealed || cell.adjacent == 0) return RevealResult(board)
        val nearby = board.neighbors(row, col).map { board.cells[it] }
        if (nearby.count { it.quarantined } != cell.adjacent) return RevealResult(board)
        var next = board
        var delta = 0
        for (entry in nearby) {
            if (entry.quarantined || entry.revealed) continue
            val result = reveal(next, entry.row, entry.col)
            next = result.board
            delta += result.revealedDelta
            if (result.hitMine) return RevealResult(next, true, delta)
        }
        return RevealResult(next, revealedDelta = delta)
    }

    fun revealMines(board: Board, explodedRow: Int, explodedCol: Int): Board =
        board.copy(cells = board.cells.map { cell ->
            if (cell.mine) cell.copy(revealed = true, exploded = cell.row == explodedRow && cell.col == explodedCol)
            else cell
        })
}
