package com.social_media;

// Клас ParentControl, що спадкує NetworkParticipant та реалізує PublicationPlan
// Представляє батьківський контроль для обмеження перегляду контенту
public class ParentControl extends NetworkParticipant implements PublicationPlan {
    // Лімітація часу в хвилинах
    private int timeLimit;
    // Вікове обмеження для контенту
    private int ageRestriction;

    // Конструктор для ініціалізації батьківського контролю
    public ParentControl(int id, String name, int timeLimit, int ageRestriction) {
        super(id, name);
        this.timeLimit = timeLimit;
        this.ageRestriction = ageRestriction;
    }

    // Геттер для отримання лімітації часу
    public int getTimeLimit() {
        return timeLimit;
    }

    // Геттер для отримання вікового обмеження
    public int getAgeRestriction() {
        return ageRestriction;
    }

    // Реалізація методу входу через єдиний акаунт
    @Override
    public void loginWithSSO() {
        System.out.println("[SSO] Батьківський контроль " + getName() + " активовано через єдиний акаунт");
    }

    // Реалізація методу налаштування приватності
    @Override
    public void configurePrivacy() {
        System.out.println("[Приватність] Батьківський контроль " + getName() + " налаштував параметри обмежень");
    }

    // Реалізація методу для планування публікації
    @Override
    public void planPublication(String text) {
        System.out.println("[Планування] Батьківський контроль " + getName() + " запланував огляд контенту: \"" + text + "\"");
    }

    // Метод для обмеження перегляду контенту
    public void restrictViewing(int userAge) {
        if (userAge >= ageRestriction) {
            System.out.println("[Обмеження] Батьківський контроль " + getName() + ": користувач дозволений до перегляду (вік: " + userAge + ")");
        } else {
            System.out.println("[Обмеження] Батьківський контроль " + getName() + ": перегляд ЗАБОРОНЕНИЙ (вік користувача: " + userAge + ", мінімум: " + ageRestriction + ")");
        }
    }

    // Метод для перевірки часового ліміту
    public void checkTimeLimit(int spentMinutes) {
        if (spentMinutes <= timeLimit) {
            System.out.println("[Час] Батьківський контроль " + getName() + ": користувач в межах ліміту (витрачено: " + spentMinutes + " хв, ліміт: " + timeLimit + " хв)");
        } else {
            System.out.println("[Час] Батьківський контроль " + getName() + ": ЧАС ВИТРАЧЕНО (витрачено: " + spentMinutes + " хв, ліміт: " + timeLimit + " хв)");
        }
    }
}
