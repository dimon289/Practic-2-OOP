// Головний файл демонстрації роботи системи соціальної мережі
import { User } from "./User";
import { Moderator } from "./Moderator";
import { ParentControl } from "./ParentControl";
import { Post } from "./Post";
import { Comment } from "./Comment";
import { RecommendationService } from "./RecommendationService";

function main(): void {
  console.log("========================================");
  console.log("  Демонстрація соціальної мережі - TypeScript OOP");
  console.log("========================================\n");

  console.log("=== 1. ІНІЦІАЛІЗАЦІЯ УЧАСНИКІВ МЕРЕЖІ ===\n");
  const user1 = new User(1, "Alice", 100);
  const user2 = new User(2, "Bob", 200);
  const moderator = new Moderator(101, "Charlie", 2);
  const parentControl = new ParentControl(201, "Family", 120, 13);
  console.log("[✓] Створено 2 користувачів, 1 модератора, 1 батьківський контроль\n");

  console.log("=== 2. ВХІД ЧЕРЕЗ ЄДИНИЙ АКАУНТ (SSO) ===\n");
  user1.loginWithSSO();
  user2.loginWithSSO();
  moderator.loginWithSSO();
  parentControl.loginWithSSO();
  console.log();

  console.log("=== 3. НАЛАШТУВАННЯ ПРИВАТНОСТІ ===\n");
  user1.configurePrivacy();
  moderator.configurePrivacy();
  parentControl.configurePrivacy();
  console.log();

  console.log("=== 4. ПЛАНУВАННЯ ПУБЛІКАЦІЙ ===\n");
  user1.planPublication("Мій перший допис про подорожі!");
  user2.planPublication("Займаюсь спортом та здоровим способом життя");
  moderator.planPublication("Оголошення: нові правила спільноти");
  console.log();

  console.log("=== 5. ПУБЛІКАЦІЇ ТА КОМЕНТАРІ ===\n");
  const post1 = new Post(1001, "Шикарний день на пляжі! 🌊");
  post1.display();
  const comment1 = new Comment(2001, "Alice", "Виглядає чудово!");
  const comment2 = new Comment(2002, "Bob", "Хочу туди ж!");
  const comment3 = new Comment(2003, "Charlie", "Дотримуйтесь правил спільноти!");
  post1.addComment(comment1);
  post1.addComment(comment2);
  post1.addComment(comment3);
  console.log();

  console.log("[Коментарі] Коментарі до публікації:");
  post1.getComments().forEach((c) => c.display());
  console.log();

  console.log("[Редагування] Користувач змінює свій коментар:");
  comment1.edit("Це просто чудово! Приголомшливо!");
  console.log();

  console.log("=== 6. ОСКАРЖЕННЯ ВИДАЛЕННЯ ===\n");
  post1.delete();
  user1.appealDeletion(post1.getId());
  console.log();

  console.log("=== 7. МОДЕРАЦІЯ ===\n");
  moderator.reviewContent(post1.getId());
  moderator.provideExplanation(post1.getId());
  console.log();

  console.log("=== 8. БАТЬКІВСЬКИЙ КОНТРОЛЬ ===\n");
  parentControl.restrictViewing(15);
  parentControl.restrictViewing(10);
  parentControl.checkTimeLimit(90);
  parentControl.checkTimeLimit(150);
  console.log();

  console.log("=== 9. СЛУЖБА РЕКОМЕНДАЦІЙ ===\n");
  const recService = new RecommendationService();
  recService.getRecommendations(user1.getId()).forEach((rec, idx) => {
    console.log(`[Рекомендації] (${idx + 1}) ${rec}`);
  });
  console.log();
  post1.requestRecommendations(recService, user2.getId());
  console.log();

  console.log("=== 10. ПРОФІЛЬ КОРИСТУВАЧА (Final метод) ===\n");
  user1.showProfile();
  console.log();
  user2.showProfile();
  console.log();

  console.log("=== 11. СТВОРЕННЯ НОВОЇ ПУБЛІКАЦІЇ ===\n");
  const post2 = new Post(1002, "Новий проект у розробці!");
  post2.display();
  const comment4 = new Comment(2004, "Alice", "Відлично! Чекаю оновлень!");
  post2.addComment(comment4);
  console.log();

  console.log("=== 12. АГРЕГАЦІЯ (Користувач має публікації) ===\n");
  const userPosts: Post[] = [post1, post2];
  console.log(`[Агрегація] Користувач ${user1.getName()} має публікації:`);
  userPosts.forEach((p) => p.display());
  console.log();

  console.log("========================================");
  console.log("  Демонстрація завершена успішно!");
  console.log("========================================");
}

main();
