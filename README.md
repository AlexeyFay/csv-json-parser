# csv-json-parser
Учебный проект на Java Core: парсер CSV в JSON с валидацией данных. 

Простой парсер на чистом Java Core, который:
• Читает CSV-файл с пользователями
• Валидирует email (наличие @ и .)
• Фильтрует только активных пользователей
• Сохраняет результат в JSON-формате

## 🛠 Технологии
• Java 21 (record, Stream API, try-with-resources)
• java.nio.file, java.util.stream

## 🚀 Как запустить
1. Положи файл `users.csv` в `src/resources/`
2. Запусти `Main.java`
3. Результат появится в `src/resources/active_users.json`
