# Соответствие техническому заданию MusicFlow+

| Требование ТЗ | Реализация | Изменённые файлы | Проверка | Статус |
|---|---|---|---|---|
| Постоянное избранное в Room | `TrackRepositoryImpl` работает через `TrackDao`, избранное наблюдается как `Flow` | `data/repository/TrackRepositoryImpl.kt`, `data/local/*`, `di/AppModule.kt` | `testDebugUnitTest`, сборка debug | Выполнено |
| История и поиск по истории | Существующие Room DAO, repository и use case сохранены; ViewModel переведён на Hilt | `history/HistoryViewModel.kt`, `history/HistoryScreen.kt` | `testDebugUnitTest` | Выполнено |
| Онлайн-музыка без ключа | Для рабочего режима без регистрации выбран публичный iTunes Search API через Retrofit2; результаты содержат реальные preview URL и обложки | `data/remote/JamendoApi.kt`, `JamendoDtos.kt`, `SearchOnlineTracksUseCase.kt`, `di/AppModule.kt` | Реальный запрос `https://itunes.apple.com/search` вернул результаты и preview URL; debug build | Выполнено как замена Jamendo |
| Jamendo API из исходного ТЗ | Не используется в рабочем режиме, потому что Jamendo требует client_id, а доступный тестовый ID при проверке оказался suspended | `docs/tech-spec-compliance.md` | Проверка API вернула `Jamendo Api Suspended Application Error` | Ограничение ТЗ |
| Hilt | Application, module, repositories/use cases и основные ViewModel используют Hilt | `MusicFlowApplication.kt`, `di/AppModule.kt`, ViewModel-файлы | `kspDebugKotlin`, debug build | Выполнено |
| MediaSessionService и foreground playback | Добавлен `MusicPlaybackService`, `MediaSession`, foreground media-playback manifest permissions; ExoPlayer вынесен в общий `PlaybackEngine` | `playback/*`, `PlayerManager.kt`, `AndroidManifest.xml` | Компиляция Media3-интеграции | Частично: требуется connected-device проверка уведомления и lock screen |
| Мини-плеер | Отображается только при активном треке, кнопка управляет play/pause, карточка открывает полный плеер | `MusicFlowApp.kt`, `BottomPlayer.kt` | Debug build | Выполнено |
| Демо-заглушки избранного | Удалена кнопка добавления Demo Track; добавление выполняется для реального трека | `FavoritesScreen.kt` | Debug build | Выполнено |
| Единая тёмная тема | Централизованная Material 3 dark color scheme: `#101114`, графитовые поверхности, синий акцент | `ui/theme/Color.kt`, `Theme.kt` | Debug build | Выполнено |
| Адаптивность и ориентация | Compose-раскладки используют доступную ширину; текущий проект не содержит отдельного landscape layout | Экранные Compose-файлы | Сборка | Частично: нужен ручной emulator UI pass |
| Строковые ресурсы | Основные старые экраны всё ещё содержат hardcoded строки | `res/values/strings.xml`, экранные файлы | Поиск исходников | Не выполнено полностью |

## Ограничения

- Онлайн-поиск работает через iTunes Search API без API-ключа. Это отклонение от требования ТЗ использовать Jamendo, сделанное для рабочего запуска без регистрации и ключей.
- Для полного подтверждения фонового режима нужен подключённый эмулятор/устройство: запуск, сворачивание приложения, системное уведомление и lock-screen controls.
- Полный визуальный ручной прогон макетов и вынос всех пользовательских строк в `strings.xml` требуют отдельного UI-прохода.
