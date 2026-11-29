# SIGNAL // BREACH 2.0 — кроссплатформенное развитие

Дата решения: 2026-11-29. Владелец: «Следующую версию мы уже делаем на Kotlin ... App Store, Play Market и RuStore ... планируем уже внедрять рекламу ... версия 2.0 должна быть уже такой».

## Цели
- Kotlin, Android и iOS; выход в RuStore, Google Play и App Store.
- Рекламная монетизация бесплатной игры.
- Сохранение визуальной идентичности, кампании, Free Run, механики, локального прогресса, RU/EN, звука и офлайн-режима.
- Не изменять находящуюся на модерации 1.0.1 до результата (кроме обязательных исправлений).
- Backend — отдельное направление, не обязательное условие 2.0.

## Рекомендуемая архитектура (гипотеза для проверки)
Kotlin Multiplatform + Compose Multiplatform: общий движок и состояние игры, данные кампании, локализация, общие UI-компоненты и тесты. Платформенные адаптеры сохранений/звука/системного Share/жизненного цикла/рекламы. Веб-версия может остаться отдельно. Не удалять v1 до подтверждения паритета и миграции.
- [KMP quickstart](https://kotlinlang.org/docs/multiplatform/quickstart.html)
- [Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/)
- [App Store submission](https://developer.apple.com/app-store/submitting/)

## Этапы
1. Завершить модерацию и первый релиз 1.0.1. Сохранить проверенный APK и release provenance.
2. Spike KMP Android/iOS: экран поля, обработка жестов, звук, производительность, сборки CI. Для iOS нужен macOS/Xcode; оценить macOS runner, тестирование на iPhone, Apple Developer, доступность аккаунтов и региональные ограничения всех магазинов. Не считать платформы доступными до проверки.
3. Портировать движок, кампанию, Free Run, UI, локализацию, результаты и тесты. Сравнить с v1, устранить старые QA-риски (жесты/большие поля/автосохранение) при переносе.
4. Android migration gate: сохранить applicationId, совместимый production signing cert, поднять versionCode, явно перенести WebView localStorage (кампания, активная партия, рекорды, настройки) в native storage; тест обновления v1.0.1→v2 без удаления, проверка повторного запуска и неудачной миграции. Учитывать существующий ключ при выборе Play App Signing, не потерять возможность кросс-магазинного обновления. iOS bundle ID и подпись определить отдельно.
5. Выбрать рекламную сеть по реально доступным выплатам, стране, SDK Android/iOS, магазинам и условиям. Не выбранные сети/форматы — гипотезы. Общий интерфейс + адаптеры; тестовые объявления, выключатель, graceful fallback офлайн, лимиты показов, без прерывания партии. Обновить privacy policy, consent и декларации, включая применимый ATT на iOS; проверить возраст/политику рекламы.
6. QA Android/iOS и upgrade gate, карточки трёх магазинов, подписи, сборки, отдельное согласование публикации. Сроки, порядок магазинов и конкретные версии библиотек не утверждены.

## Источники
- [Product Hub](https://github.com/hoseantonio85-art/product-hub/blob/main/notes/signal-breach.md)
- [Реклама](https://github.com/hoseantonio85-art/product-hub/blob/main/notes/mobile-app-ad-monetization.md)
- [#18](https://github.com/hoseantonio85-art/signal-breach/issues/18), [#7](https://github.com/hoseantonio85-art/signal-breach/issues/7), [#22](https://github.com/hoseantonio85-art/signal-breach/issues/22).
