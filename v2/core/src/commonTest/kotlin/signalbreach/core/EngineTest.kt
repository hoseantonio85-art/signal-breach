package signalbreach.core

import kotlin.test.*

class EngineTest {
    private fun cornerBoard(): Board {
        val board = Engine.createBoard(3, 3, 1)
        return board.copy(generated = true, cells = board.cells.mapIndexed { i, cell ->
            cell.copy(mine = i == 0, adjacent = if (i != 0 && 0 in board.neighbors(cell.row, cell.col)) 1 else 0)
        })
    }

    @Test fun classicFirstClick() {
        val board = Engine.generateBoard(Engine.createBoard(9, 9, 10), 4, 4, { .34 })
        assertEquals(10, board.cells.count { it.mine })
        assertTrue((board.neighbors(4, 4) + 40).none { board.cells[it].mine })
        assertTrue(board.generated)
    }

    @Test fun insetCampaignCornersAndEdges() {
        for ((rows, cols, mines) in listOf(Triple(14,14,40), Triple(15,15,47), Triple(16,16,54), Triple(16,18,62))) {
            for ((r,c) in listOf(0 to 0, 0 to cols-1, rows-1 to 0, rows-1 to cols-1, 0 to cols/2, rows/2 to 0)) {
                val board = Engine.generateBoard(Engine.createBoard(rows,cols,mines), r,c,{ .37 },SafeZone.INSET_3X3)
                assertEquals(mines, board.cells.count { it.mine })
                val r0 = (r-1).coerceIn(0,rows-3)
                val c0 = (c-1).coerceIn(0,cols-3)
                for (y in r0 until r0+3) for (x in c0 until c0+3) assertFalse(board.cells[y*cols+x].mine)
                assertFalse(Engine.reveal(board,r,c).hitMine)
            }
        }
    }

    @Test fun floodRevealWins() {
        val board = Engine.createBoard(3,3,0).copy(generated = true)
        val result = Engine.reveal(board,1,1)
        assertFalse(result.hitMine)
        assertEquals(9,result.revealedDelta)
        assertTrue(result.board.isWon)
        assertEquals(0,board.revealedSafeCount)
    }

    @Test fun marksKeepOriginAndAreReversible() {
        var board = Engine.toggleMark(cornerBoard(),0,0,MarkOrigin.SCAN)
        board = Engine.toggleMark(board,2,2,MarkOrigin.QUARANTINE)
        assertEquals(2,board.quarantinedCount)
        assertEquals(MarkOrigin.SCAN,board.cells[0].markOrigin)
        assertEquals(MarkOrigin.QUARANTINE,board.cells[8].markOrigin)
        assertSame(board,Engine.reveal(board,2,2).board)
        board = Engine.toggleMark(board,2,2,MarkOrigin.SCAN)
        assertEquals(MarkOrigin.SCAN,board.cells[8].markOrigin)
        board = Engine.toggleMark(board,2,2,MarkOrigin.SCAN)
        assertFalse(board.cells[8].quarantined)
        assertNull(board.cells[8].markOrigin)
    }

    @Test fun legacyMarkDefaultsToScan() {
        val original = cornerBoard()
        val legacy = original.copy(cells = original.cells.mapIndexed { i,c -> if (i==0) c.copy(quarantined = true) else c })
        assertFalse(Engine.toggleMark(legacy,0,0).cells[0].quarantined)
    }

    @Test fun incorrectChordRecordsActualMine() {
        var board = Engine.reveal(cornerBoard(),1,1).board
        board = Engine.toggleMark(board,0,1)
        val result = Engine.chord(board,1,1)
        assertTrue(result.hitMine)
        assertEquals(0,result.board.explodedCell?.row)
        assertEquals(0,result.board.explodedCell?.col)
        assertEquals(1,Engine.revealMines(result.board,0,0).cells.count { it.exploded })
    }

    @Test fun correctChordWinsAndWrongCountIsNoop() {
        val board = Engine.reveal(cornerBoard(),1,1).board
        assertSame(board,Engine.chord(board,1,1).board)
        val result = Engine.chord(Engine.toggleMark(board,0,0),1,1)
        assertTrue(result.board.isWon)
        assertFalse(result.hitMine)
    }

    @Test fun denseFallbackAndBounds() {
        val board = Engine.generateBoard(Engine.createBoard(3,3,8),1,1,{ .2 })
        assertEquals(8,board.cells.count { it.mine })
        assertFalse(board.cells[4].mine)
        assertSame(board,Engine.reveal(board,0,3).board)
    }

    @Test fun blackIceFitsAndNeighborCountsAgree() {
        val board = Engine.generateBoard(Engine.createBoard(16,30,99),0,0,{ .37 })
        assertEquals(480,board.cells.size)
        assertEquals(99,board.cells.count { it.mine })
        for (cell in board.cells.filterNot { it.mine })
            assertEquals(board.neighbors(cell.row,cell.col).count { board.cells[it].mine },cell.adjacent)
    }
}
