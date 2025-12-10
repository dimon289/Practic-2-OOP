# Practic-2-OOP

Імітаційний прототип об'єктно-орієнтованого проєкту соціальної мережі на TypeScript.

## Опис проєкту

Демонстраційна консольна програма, що повторює вимоги з каталогу `docs/` (use-case, class, sequence, state UML). Реалізовано мінімальну логіку та вивід у консоль для перевірки зв'язків між класами.

## Компоненти системи
- **NetworkParticipant** (abstract class) – базовий клас учасників
- **PublicationPlan** (interface) – планування публікацій
- **User** – користувач соцмережі, має final-метод `showProfile()` (не перевизначати)
- **Moderator** – модератор, перегляд/пояснення
- **ParentControl** – батьківський контроль, вікові та часові обмеження
- **Post** – публікація (композиція з `Comment`, залежність від `RecommendationService`)
- **Comment** – коментар до публікації
- **RecommendationService** – служба рекомендацій
- **main.ts** – демонстрація сценаріїв

## Взаємозв'язки
- **Наслідування**: `User`, `Moderator`, `ParentControl` <- `NetworkParticipant`
- **Реалізація**: усі три реалізують `PublicationPlan`
- **Композиція**: `Post` містить `Comment`
- **Агрегація**: користувач оперує колекцією `Post`
- **Залежність**: `Post` використовує `RecommendationService`

## Необхідні інструменти
- Node.js 18+ (рекомендовано) та npm

## Встановлення залежностей
```bash
npm install
```

## Компіляція
```bash
npm run build
# або безскриптово: npx tsc
```
Вихідні `.js` файли розміщуються у каталозі `dist/`.

## Запуск
```bash
npm start
# або: node dist/main.js
```
Програма виведе послідовну демонстрацію всіх сценаріїв (SSO, приватність, планування, модерація, обмеження, рекомендації тощо).

## Структура проєкту
```
Practic-2-OOP/
├── README.md
├── .gitignore
├── package.json
├── tsconfig.json
├── docs/
│   ├── class.puml
│   ├── requirments.md
│   ├── sequence.puml
│   ├── state.uml
│   └── usecase.puml
├── src/
│   ├── Comment.ts
│   ├── Moderator.ts
│   ├── NetworkParticipant.ts
│   ├── ParentControl.ts
│   ├── Post.ts
│   ├── PublicationPlan.ts
│   ├── RecommendationService.ts
│   ├── User.ts
│   └── main.ts
└── dist/              # згенеровані файли після збірки
```

## Демонстровані концепції OOP
1. Абстрактний клас (`NetworkParticipant`)
2. Інтерфейс (`PublicationPlan`)
3. Наслідування та поліморфізм (override `loginWithSSO`, `configurePrivacy`, `planPublication`)
4. Інкапсуляція (приватні поля + гетери/сетери)
5. Композиція (`Post` *-- `Comment`)
6. Агрегація (список постів у користувача в демо-сценарії)
7. Залежність (`Post` -> `RecommendationService`)
8. Псевдо-final метод (`User.showProfile`) як домовленість не перевизначати

## Примітки
- Всі назви класів/методів/змінних англійською; коментарі українською.
- Жодних зовнішніх сервісів чи БД; лише консольні повідомлення.
- За потреби повторіть збірку після змін: `npm run build`.