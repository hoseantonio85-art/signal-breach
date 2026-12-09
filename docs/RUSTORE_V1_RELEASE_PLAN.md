# SIGNAL//BREACH — план первого релиза RuStore (v1)

## АКТУАЛЬНО — 2026-12-10: первый публичный релиз RuStore

- Владелец 2026-12-10 подтвердил: «у игры есть первый релиз на рустор». Веха первой публикации достигнута по подтверждению владельца. Последняя отправленная на модерацию версия — 1.0.1 / versionCode 1000001; точная дата публикации, версия в публичной карточке и URL пока отдельно не сверены.
- Production-подпись и тест обновления 1.0.0 → 1.0.1 с сохранением прогресса уже подтверждены. Остаётся проверить чистую установку непосредственно из RuStore, сохранить карточку/URL и точную версию, наблюдать за отзывами и ошибками. Не считать все QA-сценарии закрытыми.
- Стабильную v1 поддерживать без лишних изменений; новые функции развивать отдельно в v2.0: Kotlin, Android/iOS, RuStore / Google Play / App Store, реклама. KMP + Compose Multiplatform — гипотеза для spike, не утверждённая архитектура. Backend — самостоятельное направление, не обязательный scope v2.0.
- Для Android v2 сохранить package, совместимую подпись, увеличить versionCode, мигрировать сохранения и проверить обновление поверх публичной v1. [План v2](V2_MULTIPLATFORM_PLAN.md) · [#18](https://github.com/hoseantonio85-art/signal-breach/issues/18) · [#22](https://github.com/hoseantonio85-art/signal-breach/issues/22).

## ИСТОРИЯ — 2026-11-29: v1.0.1 ожидает модерации RuStore; направление v2.0

- Владелец подтвердил: «Версия 1.0.1 ожидает модерации». Карточка заведена, подписанный APK загружен, версия отправлена. **Не считать опубликованной до подтверждения RuStore.** На экране Console указан стандартный срок до 7 дней, в отдельных случаях до 2 недель; это не гарантия срока.
- Production 1.0.1 (code 1000001, package `com.hoseantonio85.signalbreach`), [проверенная сборка](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46261169409), [архив APK до 2026-12-06](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46261169409/artifacts/15310515590). Сохранить локально. Владелец подтвердил сохранение прогресса при обновлении 1.0.0→1.0.1; результаты всех отдельных QA-сценариев не подтверждены.
- Материалы карточки: описание, пять настоящих Android-скриншотов, оформленная промосерия и квадратная неоновая иконка без текста, рамки и скруглений подготовлены. Какой именно набор загрузился в магазин, отдельно не сверялся. Не заявлять юридическую проверку всех деклараций.
- До результата модерации v1 не менять, кроме необходимых исправлений по замечаниям магазина. [Релизная задача #7](https://github.com/hoseantonio85-art/signal-breach/issues/7) остаётся открытой.
- **Решение владельца:** целевая следующая major-версия 2.0 — Kotlin, Android/iOS, RuStore / Google Play / App Store, рекламная монетизация. Предложение архитектуры: Kotlin Multiplatform + Compose Multiplatform, сначала spike на обеих платформах; окончательный выбор архитектуры и SDK после проверки. [План v2](V2_MULTIPLATFORM_PLAN.md), [#18](https://github.com/hoseantonio85-art/signal-breach/issues/18). Backend [#22](https://github.com/hoseantonio85-art/signal-breach/issues/22) — независимый backlog, не обязательный scope 2.0.
- Android-обновление v2 сохраняет package и совместимую production-подпись, увеличивает versionCode и мигрирует WebView localStorage в новое хранилище. Проверить Play App Signing до первой публикации Google Play. iOS требует macOS/Xcode, тестирования на iPhone, отдельной подписи и Apple Developer. Реклама не должна ломать офлайн-игру; сеть, выплаты, формат и частота пока не выбраны.


## ИСТОРИЯ — 2026-11-29: контрольное обновление подтверждено

- [x] Подписаны production 1.0.0 и 1.0.1 одним постоянным ключом. [CI 1.0.1](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46261169409) успешен; проверены package `com.hoseantonio85.signalbreach`, versionCode `1000001`, подпись. Исходный коммит `ca364171`.
- [x] Владелец после контрольного обновления 1.0.0 → 1.0.1 сообщил: «прогресс сохранён». Основной upgrade gate пройден на устройстве владельца. Отдельного подтверждения каждого сценария (активная партия, язык, звук) не получено; не выдавать это за исчерпывающий QA.
- Предложенный первый магазинный выпуск — **1.0.1**. [Подписанный APK (ZIP)](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46261169409/artifacts/15310515590), доступен до 2026-12-06. Сохранить файл локально; не пересобирать без необходимости. [Иконка 512×512](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46261169409/artifacts/15310625319). 
- Feature freeze сохраняется: никаких новых функций, рекламы, Kotlin или backend до релиза.
- [ ] Следующий этап — [карточка RuStore](RUSTORE_STORE_LISTING_DRAFT.md), реальные скриншоты 1.0.1, подтверждение правообладателя/контакта, декларации данных и возраста, проверка офлайн/сетевой активности, утверждение privacy notice. Отправка на модерацию только с отдельного согласия владельца. **Игра ещё не опубликована.**
- [Релизная задача #7](https://github.com/hoseantonio85-art/signal-breach/issues/7) — live-статус. Долгосрочные планы: [Kotlin #18](https://github.com/hoseantonio85-art/signal-breach/issues/18), [backend #22](https://github.com/hoseantonio85-art/signal-breach/issues/22), реклама — после v1.


## ИСТОРИЯ — 2026-11-29: подготовка контрольного обновления

- [x] PR #21 (release CI) и PR #23 (1.0.0) объединены. [Production 1.0.0](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46186692753) подписана отдельным постоянным ключом владельца, сертификат совпал, Android package `com.hoseantonio85.signalbreach`, code `1000000`. Исходный коммит `7cdac554`; [архив APK](https://github.com/hoseantonio85-art/signal-breach/actions/runs/46186692753/artifacts/15280255812) доступен до 2026-12-05. Сохранить локально.
- [x] Отзыв владельца по установленной production 1.0.0: «вроде нормально всё. до первого релиза видимо правок не будет.» Это предварительная проверка, не полный документированный QA.
- **Решение:** feature freeze до первого релиза. Никаких новых механик, UX, рекламы, backend, Kotlin или рефакторинга; только блокирующие ошибки, если найдутся.
- [ ] Контрольная версия `1.0.1 / versionCode 1000001` подготовлена в main: изменены только версии package/lock и документация. Запустить вручную [RuStore release candidate](https://github.com/hoseantonio85-art/signal-breach/actions/workflows/rustore-release.yml) из main. Проверить подпись тем же production сертификатом, скачать APK. Не публиковать автоматически.
- [ ] Установить 1.0.1 **поверх** установленной production 1.0.0, без удаления; проверить сохранность кампании, незавершённой партии и настроек. Не считать upgrade QA успешным до подтверждения владельца. Предпочтительный первый магазинный выпуск — проверенная 1.0.1, если тест успешен.
- [ ] Скриншоты реального Android, контакты, декларации, карточка RuStore, отдельно согласованная отправка на модерацию. **Публикации пока нет.**
- Долгосрочно: [Kotlin #18](https://github.com/hoseantonio85-art/signal-breach/issues/18), [backend #22](https://github.com/hoseantonio85-art/signal-breach/issues/22), реклама — отдельное исследование после v1. Актуальный live статус: [issue #7](https://github.com/hoseantonio85-art/signal-breach/issues/7). Ключ и пароли не записывать в Git.


## Релизный статус — 2026-11-13
- **Инфраструктура:** [PR #21](https://github.com/hoseantonio85-art/signal-breach/pull/21) объединён в `main` (e8015755). Сборка без production ключа, подпись отдельно, проверка permissions. Pages и Android debug после merge успешны.
- **Готовится версия:** [Draft PR #23](https://github.com/hoseantonio85-art/signal-breach/pull/23) меняет только версию с `0.2.12` на **`1.0.0`** (`versionCode=1000000`, `com.hoseantonio85.signalbreach`). Оставить Draft до CI и утверждения владельцем production identity. `main` пока 0.2.12.
- **Нет пока:** production keystore, подписанного APK, фактического production upgrade-теста, финальной карточки и публикации в RuStore. Личный прогресс тестовой APK не переносить; production 1.0.0→1.0.1 обязательно с сохранениями.
- [Release operations](RUSTORE_RELEASE_OPERATIONS.md) · [START_HERE](START_HERE.md) · [Issue #7](https://github.com/hoseantonio85-art/signal-breach/issues/7).


## Решение о технологической эволюции (2026-11-12)

- RuStore v1 выпускается на текущем стеке **React + TypeScript + Capacitor, офлайн и без бэкенда**. Это не мешает впоследствии перейти на Kotlin/Jetpack Compose и/или внедрить API, БД, облачные функции в **том же приложении RuStore**. Два направления независимы: [Kotlin #18](https://github.com/hoseantonio85-art/signal-breach/issues/18), [backend #22](https://github.com/hoseantonio85-art/signal-breach/issues/22).
- Для всех production обновлений сохранить утверждённый Android `applicationId`, совместимую production подпись (залог — сохранённый release keystore) и повышать `versionCode`. Новый технологический стек **не требует** другой карточки магазина или новой установки сам по себе.
- При полной миграции **Capacitor WebView → Kotlin native** данные `localStorage` не переходят автоматически в Room/DataStore: заранее спроектировать формат версионируемых сохранений, bridge/миграцию, проверить настоящие старые production сохранения и обновление поверх, предусмотреть восстановление/rollback.
- Текущий **личный debug прогресс** перед v1 не переносить — согласованное исключение. Не применять это исключение к прогрессу пользователей production.
- Backend/Kotlin — **после v1, только отдельное решение**, не добавлять в release blockers и не начинать переписывание сейчас.


**Актуально:** 2026-11-06. **База:** `main`, GitHub Pages / GitHub Android test pre-release `v0.2.12`. **Статус:** продуктовая механика v1 согласована, выпуск в RuStore **ещё не готов**. Этот документ не означает публикацию в магазине.

**Новое решение владельца 2026-11-06:** личный прогресс текущей тестовой установки не имеет значения. **Перенос тестовых сохранений не является release blocker**. Допускается удалить тестовую APK при переходе на production-сертификат, предупредив о сбросе прогресса. Это не отменяет требования к бесшовным обновлениям **между будущими production-версиями**. Новая безопасная ветка подготовки: `prep/rustore-release-candidate`; в ней только release CI и документация, без правок игровой механики.

## Продуктовое решение: классический Minesweeper, без No Guess

- В стандартном Minesweeper возможны неизбежные угадывания, вплоть до 50/50; отдельные сервисы предлагают специальные No Guess режимы с фильтрацией полей. Не требовать безугадывательной решаемости каждой генерации в v1. Источник: [Minesweeper Online — Игровой процесс](https://minesweeper.online/ru/help/gameplay), [No Guess — отдельный режим](https://minesweeper.online/help/gameplay).
- В нашем тестировании реальные 50/50/вынужденные риски обнаруживались и на ранних, и на поздних операциях, но уменьшение плотности на OP 07–10 (текущие 40/47/54/62 мины) существенно повысило проходимость.
- **Полевой отзыв игрока 2026-11-06:** **дошёл до OP 10**, раньше застревал примерно на OP 07–08, нынешний баланс «вроде норм в целом». Это аргумент **заморозить механику для v1**. OP10 пока **не подтверждена как завершённая** — не утверждать полного прохождения кампании.
- [#8 — исследование и баланс](https://github.com/hoseantonio85-art/signal-breach/issues/8) закрыта как продуктово решённая. No Guess, сканер/кредиты и дальнейшая ребалансировка — только по отдельной обратной связи после релиза.

## Целевой минимальный релиз

Полностью офлайн Android-игра на Capacitor/React, русская + английская локализации, 10 сюжетных OP и Free Run, розовые постоянные отметки из Скана и оранжевые временные гипотезы Карантина, локальное продолжение партии и прогресс. Бесплатно, без рекламы, логина и встроенных покупок.

**Нет в v1:** Kotlin-реализация [#18](https://github.com/hoseantonio85-art/signal-breach/issues/18), runtime No Guess solver, сканер/кредиты [#6](https://github.com/hoseantonio85-art/signal-breach/issues/6), новая экономика. Текст «Поделиться» [#14](https://github.com/hoseantonio85-art/signal-breach/issues/14) не блокирует, если native share работает.

## Этап 1 — Release blocker: отдельная подпись и настоящая сборка

- [ ] Выбрать production identity / version для RuStore: предполагаемо `com.hoseantonio85.signalbreach`, versionName `1.0.0` и растущий versionCode; сравнить с текущим тестовым `0.2.12 / code 2012`.
- [ ] Сделать **настоящий** `assembleRelease` (или согласованный AAB), а не публиковать `assembleDebug`, даже если его просто переподписать. Проверить release build: `android:debuggable=false`, Manifest permissions, offline assets, minSdk/targetSdk, иконка, размеры.
- [ ] Сгенерировать **отдельный production signing keystore**, без коммита в публичный Git, хранить резервную копию только в приватном хранилище, настроить секреты GitHub с ограничением release-job. Проверять подпись **финального** APK, package, versionCode и условия обновления. Текущая подпись GitHub тестовых APK (`df9eef...5185e6`) — **test-only**.
- [x] **Перенос тестового прогресса исключён из P0 по решению владельца (2026-11-06).** Production-подпись будет отличаться от debug, поэтому новая версия с тем же package ID не установится поверх тестовой. Перед контрольной установкой production APK явно предупредить, что тестовую придётся удалить, а текущий прогресс может исчезнуть. Импорт/экспорт для v1 **не разрабатывать**; сохранённый вспомогательный `progressBackup.ts` не возвращать в UI без отдельной задачи. Не менять постоянный test keystore.
- [ ] Отдельно проверить, что **будущая production v1.0.1 устанавливается поверх v1.0.0**, сохраняет прогресс, и что production-ключ не теряется.

Официально: [RuStore — подпись APK](https://www.rustore.ru/help/developers/publishing-and-verifying-apps/app-publication/apk-signature), [RuStore — публикация APK/AAB](https://www.rustore.ru/help/developers/publishing-and-verifying-apps/app-publication).

## Этап 2 — Последний QA на Android (не переписывать игру)

- [ ] Подтвердить на установленной `0.2.12`, что **розовые и оранжевые метки стоят рядом**, не перекрашиваются при переключении, исчезают по повторному нажатию, сохраняются после закрытия. [#17](https://github.com/hoseantonio85-art/signal-breach/issues/17) закрыть только после полевого подтверждения.
- [ ] Оценить **громкость и отсутствие искажений** после усиления звука [#9](https://github.com/hoseantonio85-art/signal-breach/issues/9) на телефоне; включение/отключение, фон, возвращение. Не менять звук заранее без проверки.
- [ ] Короткий smoke: OP 10 / победа или поражение / перезапуск; несколько разных миссий; Free Run TRACE/BREACH/BLACK ICE; сохранение и возобновление, системный Back, офлайн, RU/EN, большой 16×30 pan/long-press. Не требовать от игрока ещё одного полного последовательного прохождения десяти OP ради release gate.
- [ ] Проверить минимум на реальном Android и второй распространённой конфигурации/эмуляторе, проверить AndroidManifest разрешения и корректность иконки, launcher, splash, release mode.

## Этап 3 — Карточка RuStore и модерация

- [ ] Создать и подтвердить [учётную запись разработчика RuStore](https://www.rustore.ru/help/developers/developer-account/registration-developer), если ещё нет. Регистрация для физических лиц поддерживается.
- [ ] Подготовить название, короткое и полное описание, категорию «Игры» (подкатегория из доступных в Console), возрастную маркировку, контакты, иконку и реальные **скриншоты геймплея** (а не только splash/арт), «Что нового». Проверить соответствие графики версии и отсутствие чужих товарных знаков.
- [ ] Проверить, какие данные и разрешения реально использует **именно релизный APK**, заполнить декларацию о данных и при необходимости разместить политику конфиденциальности на русском в карточке и приложении. Для офлайн-игры без персональных данных не приписывать фиктивный сервер/телеметрию.
- [ ] Загрузить production подписанную APK/AAB в консоль, проверить обработку файла, затем **отдельным явным решением владельца** отправить на модерацию. Отследить замечания и исправить релизными обновлениями.

Официальные требования: [Публикация](https://www.rustore.ru/help/developers/publishing-and-verifying-apps/app-publication), [Правила модерации](https://www.rustore.ru/help/developers/publishing-and-verifying-apps/requirement-apps), [Скриншоты/карточка](https://www.rustore.ru/help/developers/publishing-and-verifying-apps/app-publication).

## Порядок работы

**Сначала production `assembleRelease` и отдельный signing key**, параллельно карточка магазина и короткий QA звука/маркеров, затем выпуск v1.0.0, контрольная установка (без требования сохранять старый тестовый прогресс), пробное обновление production v1.0.0→v1.0.1, отправка на модерацию. Не начинать нативный Kotlin до первого RuStore релиза.

**Проверка воспроизводимости 2026-11-12:** добавлен `package-lock.json`, все релизные/тестовые/web workflow перешли на `npm ci`; в pipeline добавлена иконка RuStore 512×512, с проверкой размеров и загрузкой PNG как Actions artifact. Черновик карточки обновлён по требованиям RuStore (краткое описание до 80 символов, минимум три реальных скриншота), отдельный privacy draft.

**Первый результат:** [PR #21 — CI release run 42285765055](https://github.com/hoseantonio85-art/signal-breach/actions/runs/42285765055) — успешная unsigned `assembleRelease` сборка 0.2.12/2012. Manifest permission: INTERNET и generated internal receiver permission. Production signed APK и реальный update test пока отсутствуют.

**Подготовлено в ветке:** `.github/workflows/rustore-release.yml` проверяет unsigned `assembleRelease` на pull request без доступа к production secrets. После отдельного одобрения и merge в `main` ручной `workflow_dispatch` сможет подписать релизный APK только при наличии production secrets, проверки сертификата, версии `1.x.x`, package ID и `debuggable=false`. Готовый файл остаётся GitHub Actions artifact для QA и **не публикуется автоматически**. Пока ключ и secrets не настроены, подписанного production APK нет.

**GitHub:** основной выпуск GitHub Pages и тестовые APK продолжают идти по `main`; отдельные production secrets и release workflow не должны прикреплять production ключи к общедоступному test pre-release. Текущие `v0.2.10/11/12` — тестовые GitHub Pre-releases, а не RuStore релизы.

**Ответственный release epic:** [GitHub #7](https://github.com/hoseantonio85-art/signal-breach/issues/7).
