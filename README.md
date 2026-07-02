# DoodleDay – Креативный планер

**[Скачать в RuStore](https://www.rustore.ru/catalog/app/com.leeluiza.doodleday)**

**DoodleDay** — это удобный планер с функцией рисования прямо поверх календаря. В приложении можно создавать списки задач, клеить яркие стикеры-напоминания и рисовать свои мысли от руки. Приложение работает полностью оффлайн и хранит все записи на устройстве.

<p align="center">
  <img src="assets/screens/calendar.jpg" width="250">
  <img src="assets/screens/day.jpg" width="250">
  <img src="assets/screens/draw_calendar.jpg" width="250">
</p>

## Функционал приложения
- **Свободное рисование:** Можно писать заметки от руки или обводить важные даты прямо на календаре.
- **Интерактивная доска дня:** Детально планироваать каждый день.
- **Стикеры:** Добавлять перемещаемые стикеры любого цвета для быстрой визуализации задач.
- **Работа без интернета:** Приложение полностью офлайн, данные хранятся локально.

---

### Технологический стек
- **Язык:** Kotlin
- **UI:** Jetpack Compose (Material 3), Navigation Compose
- **Архитектура:** Clean Architecture, MVI, Многомодульность
- **Асинхронность:** Coroutines, Flow
- **Внедрение зависимостей (DI):** Dagger Hilt
- **База данных:** Room (с кастомными TypeConverters для сложных структур)
- **Мониторинг:** Firebase Crashlytics & Analytics
- **CI/CD:** GitHub Actions (автотесты, проверка PR), Firebase App Distribution

### Архитектура модулей
Приложение разбито на изолированные модули по принципу "Feature/Core":
- `:app` — EntryPoints и граф навигации.
- `:core:domain` — Чистая бизнес-логика (UseCases, Domain Models). Не имеет зависимостей от Android SDK.
- `:core:data` / `:core:database` — Имплементация репозиториев, мапперы и Room.
- `:core:ui` — Переиспользуемые Compose-компоненты.
- `:feature:calendar` / `:feature:day` — Изолированные фичи (Экраны + ViewModels).

### Сборка проекта
Для запуска проекта локально:
1. Добавьте ваш `google-services.json` в папку `app/`.
2. Если вы хотите собрать проект без Firebase, закомментируйте плагины `com.google.gms.google-services` и `crashlytics` в `build.gradle` уровня `app`.
