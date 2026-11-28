# Соответствие техническому заданию MusicFlow+

| Требование ТЗ | Реализация | Изменённые файлы | Проверка | Статус |
|---|---|---|---|---|
| Постоянное избранное в Room | `TrackRepositoryImpl` работает через `TrackDao`, избранное наблюдается как `Flow` | `data/repository/TrackRepositoryImpl.kt`, `data/local/*`, `di/AppModule.kt` | `testDebugUnitTest`, сборка debug | Выполнено |
| История и поиск по истории | Существующие Room DAO, repository и use case сохранены; ViewModel переведён на Hilt | `history/HistoryViewModel.kt`, `history/HistoryScreen.kt` | `testDebugUnitTest` | Выполнено |
| Jamendo API через Retrofit2 | Retrofit base URL Jamendo `/v3.0/track`, реальные DTO и запрос `client_id`/`namesearch` | `data/remote/JamendoApi.kt`, `JamendoDtos.kt`, `SearchOnlineTracksUseCase.kt` | Сборка; сетевой ручной тест требует `JAMENDO_CLIENT_ID` | Частично: нужен локальный ключ Jamendo |
| Секреты не попадают в Git | Ключ читается из `gradle.properties` через project property и BuildConfig | `app/build.gradle.kts` | Проверка diff/status | Выполнено |
| Hilt | Application, module, repositories/use cases и основные ViewModel используют Hilt | `MusicFlowApplication.kt`, `di/AppModule.kt`, ViewModel-файлы | `kspDebugKotlin`, debug build | Выполнено |
| MediaSessionService и foreground playback | Добавлен `MusicPlaybackService`, `MediaSession`, foreground media-playback manifest permissions; ExoPlayer вынесен в общий `PlaybackEngine` | `playback/*`, `PlayerManager.kt`, `AndroidManifest.xml` | Компиляция Media3-интеграции | Частично: требуется connected-device проверка уведомления и lock screen |
| Мини-плеер | Отображается только при активном треке, кнопка управляет play/pause, карточка открывает полный плеер | `MusicFlowApp.kt`, `BottomPlayer.kt` | Debug build | Выполнено |
| Демо-заглушки избранного | Удалена кнопка добавления Demo Track; добавление выполняется для реального трека | `FavoritesScreen.kt` | Debug build | Выполнено |
| Единая тёмная тема | Централизованная Material 3 dark color scheme: `#101114`, графитовые поверхности, синий акцент | `ui/theme/Color.kt`, `Theme.kt` | Debug build | Выполнено |
| Адаптивность и ориентация | Compose-раскладки используют доступную ширину; текущий проект не содержит отдельного landscape layout | Экранные Compose-файлы | Сборка | Частично: нужен ручной emulator UI pass |
| Строковые ресурсы | Основные старые экраны всё ещё содержат hardcoded строки | `res/values/strings.xml`, экранные файлы | Поиск исходников | Не выполнено полностью |

## Ограничения

- Для реального Jamendo-поиска необходимо добавить ключ локально в `gradle.properties`:
  `JAMENDO_CLIENT_ID=...`. Значение не добавляется в исходники и не коммитится.
- Для полного подтверждения фонового режима нужен подключённый эмулятор/устройство: запуск, сворачивание приложения, системное уведомление и lock-screen controls.
- Полный визуальный ручной прогон макетов и вынос всех пользовательских строк в `strings.xml` требуют отдельного UI-прохода.
