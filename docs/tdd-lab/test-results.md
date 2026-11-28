# Результаты тестирования

## Среда

- Ветка: `tdd-lab`
- Gradle запускался с JDK 17.0.21 и Android SDK `C:\Users\Max\AppData\Local\Android\Sdk`.
- UI/integration tests запускались на `Medium_Phone (AVD) - API 37`.

## Unit-тесты Domain

Добавлены требуемые 5 тестов в `HistoryUseCasesTest`:

1. `addHistoryEntry_savesTrackAsHistoryEntry`
2. `getHistoryEntries_returnsRepositoryFlow`
3. `deleteHistoryEntry_delegatesHistoryIdToRepository`
4. `clearHistory_delegatesToRepository`
5. `historyEntry_toTrack_preservesPlaybackData`

Для TDD-поиска добавлены ещё 6 unit-тестов в `SearchHistoryUseCaseTest`:

1. `search_matchesTitleIgnoringCase`
2. `search_matchesArtistIgnoringCase`
3. `search_trimsQuery`
4. `search_emptyQueryReturnsAllEntriesInOriginalOrder`
5. `search_noMatchesReturnsEmptyList`
6. `search_preservesRepeatedListeningsAndDoesNotMutateSource`

Команда финальной проверки JVM:

```text
./gradlew test assembleDebug --console=plain
```

Результат: `BUILD SUCCESSFUL`. Debug и Release unit test tasks завершились успешно. Новые unit-тесты: **11/11 пройдено**. Дополнительно исходный `ExampleUnitTest`: **1/1 пройдено**.

## Интеграционные тесты

`HistoryIntegrationTest` использует Room in-memory, `HistoryRepositoryImpl`, реальные use case и `HistoryViewModel`:

1. `addHistoryEntry_updatesRoomAndViewModel`
2. `deleteHistoryEntry_updatesRoomAndViewModel`
3. `clearHistory_updatesRoomAndViewModel`

Команда:

```text
./gradlew :app:connectedDebugAndroidTest --console=plain
```

Первый запуск выявил реальную гонку ожидания: `waitForIdleSync()` не ожидал завершения Room/Flow. Тестовый helper ожидания состояния был исправлен. Повторный запуск: `Finished 6 tests ...`, `BUILD SUCCESSFUL`.

Интеграционные тесты: **3/3 пройдено**.

## UI-тесты Compose

`HistoryScreenTest` содержит:

1. `historyScreen_displaysTrackTitleAndArtist`
2. `historyScreen_cancelClearDialog_keepsHistoryVisible`

Повторный connected-запуск на `Medium_Phone(AVD) - 17`: **оба UI-теста пройдены**.

UI-тесты: **2/2 пройдено**.

## TDD RED

Тесты поиска были написаны до реализации поведения. Для компиляции создан минимальный контракт `SearchHistoryUseCase`, возвращавший исходный список без фильтрации.

Команда:

```text
./gradlew :app:testDebugUnitTest --tests com.example.musicflowplus.domain.SearchHistoryUseCaseTest --console=plain
```

Фактический результат: `6 tests completed, 5 failed`. Падения были ожидаемыми и вызваны отсутствием фильтрации: не прошли поиск по названию, исполнителю, trim, отсутствие совпадений и сохранение повторов; тест пустого запроса прошёл.

## TDD GREEN

После реализации фильтрации, trim, `ignoreCase`, сохранения порядка/повторов и подключения к ViewModel/Screen та же команда завершилась `BUILD SUCCESSFUL`. Все 6 тестов поиска прошли.

## TDD REFACTOR

Вынесена проверка совпадения в приватную функцию `HistoryEntry.matches`, сохранено поведение. После refactor:

- `./gradlew :app:testDebugUnitTest --console=plain` — `BUILD SUCCESSFUL`.
- `./gradlew :app:connectedDebugAndroidTest --console=plain` — `BUILD SUCCESSFUL`, 6 connected tests.
- `./gradlew test assembleDebug --console=plain` — `BUILD SUCCESSFUL`.

## Коммиты

- `f64fcad` — Добавлены unit-тесты бизнес-логики истории прослушиваний
- `d9e0b71` — Добавлены интеграционные тесты истории прослушиваний
- `c8fe0fa` — Добавлены UI-тесты истории прослушиваний
- `239d874` — TDD RED: добавлены падающие тесты поиска по истории
- `746854b` — TDD GREEN: реализован поиск по истории прослушиваний
- `c901cea` — TDD REFACTOR: улучшена реализация поиска

Документация закоммичена коммитом `a47fa1c`. Публикация ветки не выполнена: GitHub отклонил push с локальными сохранёнными учётными данными `Shadowblack24` ошибкой HTTP 403 (`Permission to Gaguli/MusicFlowPlus.git denied`).
