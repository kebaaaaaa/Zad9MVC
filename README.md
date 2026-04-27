# Упражнение 9 — Spring MVC form (оценяване на студенти)

## Стартиране

Изисквания: Java 17+ и Maven.

```bash
mvn spring-boot:run
```

Отворете: `http://localhost:8080`

## Какво има в проекта

- **1 Controller**: `GradingController`
- **1 Service (business logic)**: `GradingService`
- **1 HTML форма**: `templates/grade-form.html`
- **1 Result страница**: `templates/grade-result.html`

## Формули

- Exam% = pointsEarned / pointsMax * 100
- Final% = 0.9 * Exam% + 0.1 * Attendance%

