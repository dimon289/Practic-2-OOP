// Головний клас для демонстрації роботи соціальної мережі
// Імітаційний прототип, що демонструє всі компоненти системи
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Демонстрація соціальної мережі - Java OOP");
        System.out.println("========================================\n");

        // === Перша частина: Створення користувачів, модератора та батьківського контролю ===
        System.out.println("=== 1. ІНІЦІАЛІЗАЦІЯ УЧАСНИКІВ МЕРЕЖІ ===\n");

        // Створення користувачів
        User user1 = new User(1, "Alice", 100);
        User user2 = new User(2, "Bob", 200);
        
        // Створення модератора
        Moderator moderator = new Moderator(101, "Charlie", 2);
        
        // Створення батьківського контролю
        ParentControl parentControl = new ParentControl(201, "Family", 120, 13);

        System.out.println("[✓] Створено 2 користувачів, 1 модератора, 1 батьківський контроль\n");

        // === Друга частина: Демонстрація входу через SSO ===
        System.out.println("=== 2. ВХІД ЧЕРЕЗ ЄДИНИЙ АКАУНТ (SSO) ===\n");
        
        user1.loginWithSSO();
        user2.loginWithSSO();
        moderator.loginWithSSO();
        parentControl.loginWithSSO();
        System.out.println();

        // === Третя частина: Налаштування приватності ===
        System.out.println("=== 3. НАЛАШТУВАННЯ ПРИВАТНОСТІ ===\n");
        
        user1.configurePrivacy();
        moderator.configurePrivacy();
        parentControl.configurePrivacy();
        System.out.println();

        // === Четверта частина: Планування публікацій ===
        System.out.println("=== 4. ПЛАНУВАННЯ ПУБЛІКАЦІЙ ===\n");
        
        user1.planPublication("Мій перший допис про подорожі!");
        user2.planPublication("Займаюсь спортом та здоровим способом життя");
        moderator.planPublication("Оголошення: нові правила спільноти");
        System.out.println();

        // === П'ята частина: Роботі з публікаціями та коментарями (композиція) ===
        System.out.println("=== 5. ПУБЛІКАЦІЇ ТА КОМЕНТАРІ ===\n");
        
        // Створення публікації користувачем
        Post post1 = new Post(1001, "Шикарний день на пляжі! 🌊");
        post1.display();
        
        // Додавання коментарів (композиція - коментарі належать публікації)
        Comment comment1 = new Comment(2001, "Alice", "Виглядає чудово!");
        Comment comment2 = new Comment(2002, "Bob", "Хочу туди ж!");
        Comment comment3 = new Comment(2003, "Charlie", "Дотримуйтесь правил спільноти!");
        
        post1.addComment(comment1);
        post1.addComment(comment2);
        post1.addComment(comment3);
        System.out.println();
        
        // Виведення коментарів
        System.out.println("[Коментарі] Коментарі до публікації:");
        for (Comment c : post1.getComments()) {
            c.display();
        }
        System.out.println();

        // Редагування коментаря
        System.out.println("[Редагування] Користувач змінює свій коментар:");
        comment1.edit("Це просто чудово! Приголомшливо!");
        System.out.println();

        // === Шоста частина: Оскарження видалення (сценарій користувача) ===
        System.out.println("=== 6. ОСКАРЖЕННЯ ВИДАЛЕННЯ ===\n");
        
        // Імітація видалення публікації
        post1.delete();
        
        // Користувач оскаржує видалення
        user1.appealDeletion(1001);
        System.out.println();

        // === Сьома частина: Розгляд та пояснення модератора ===
        System.out.println("=== 7. МОДЕРАЦІЯ ===\n");
        
        moderator.reviewContent(1001);
        moderator.provideExplanation(1001);
        System.out.println();

        // === Восьма частина: Батьківський контроль ===
        System.out.println("=== 8. БАТЬКІВСЬКИЙ КОНТРОЛЬ ===\n");
        
        System.out.println("[Перевірка] Перевірка вікових обмежень:");
        parentControl.restrictViewing(15);  // Достатньо років
        parentControl.restrictViewing(10);  // Замало років
        System.out.println();
        
        System.out.println("[Перевірка] Перевірка часових лімітів:");
        parentControl.checkTimeLimit(90);   // В межах ліміту
        parentControl.checkTimeLimit(150);  // Перевищено ліміт
        System.out.println();

        // === Дев'ята частина: Рекомендації (залежність) ===
        System.out.println("=== 9. СЛУЖБА РЕКОМЕНДАЦІЙ ===\n");
        
        RecommendationService recService = new RecommendationService();
        recService.displayRecommendations(1);
        System.out.println();
        recService.displayRecommendations(2);
        System.out.println();

        // === Десята частина: Профіль користувача (final-метод) ===
        System.out.println("=== 10. ПРОФІЛЬ КОРИСТУВАЧА (Final метод) ===\n");
        
        user1.showProfile();
        System.out.println();
        user2.showProfile();
        System.out.println();

        // === Розробка нової публікації ===
        System.out.println("=== 11. СТВОРЕННЯ НОВОЇ ПУБЛІКАЦІЇ ===\n");
        
        Post post2 = new Post(1002, "Новий проект у розробці!");
        post2.display();
        
        Comment comment4 = new Comment(2004, "Alice", "Відлично! Чекаю оновлень!");
        post2.addComment(comment4);
        System.out.println();

        // === Агрегація (користувач має публікації) ===
        System.out.println("=== 12. АГРЕГАЦІЯ (Користувач має публікації) ===\n");
        
        System.out.println("[Агрегація] Користувач " + user1.getName() + " має публікації:");
        java.util.List<Post> userPosts = new java.util.ArrayList<>();
        userPosts.add(post1);
        userPosts.add(post2);
        
        for (Post p : userPosts) {
            p.display();
        }
        System.out.println();

        // === Завершення ===
        System.out.println("========================================");
        System.out.println("  Демонстрація завершена успішно!");
        System.out.println("========================================");
    }
}
