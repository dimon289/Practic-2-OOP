// Клас User, що спадкує NetworkParticipant та реалізує PublicationPlan
import { NetworkParticipant } from "./NetworkParticipant";
import { PublicationPlan } from "./PublicationPlan";

export class User extends NetworkParticipant implements PublicationPlan {
  // Баланс або інша умовна метрика користувача
  private balance: number;

  constructor(id: number, name: string, balance: number) {
    super(id, name);
    this.balance = balance;
  }

  getBalance(): number {
    return this.balance;
  }

  setBalance(balance: number): void {
    this.balance = balance;
  }

  // Реалізація входу через єдиний акаунт
  loginWithSSO(): void {
    console.log(`[SSO] Користувач ${this.getName()} увійшов через єдиний акаунт`);
  }

  // Реалізація налаштування приватності
  configurePrivacy(): void {
    console.log(`[Приватність] Користувач ${this.getName()} налаштував параметри приватності`);
  }

  // Планування публікації
  planPublication(text: string): void {
    console.log(`[Планування] Користувач ${this.getName()} запланував публікацію: "${text}"`);
  }

  // Оскарження видалення
  appealDeletion(postId: number): void {
    console.log(`[Оскарження] Користувач ${this.getName()} оскаржує видалення допису ID: ${postId}`);
  }

  // Метод, який розглядаємо як final (не перевизначати)
  showProfile(): void {
    console.log(`[Профіль] ===== Профіль користувача ${this.getName()} =====`);
    console.log(`[Профіль] ID: ${this.getId()}`);
    console.log(`[Профіль] Ім'я: ${this.getName()}`);
    console.log(`[Профіль] Баланс: ${this.balance}`);
    console.log(`[Профіль] =====================================`);
  }
}
