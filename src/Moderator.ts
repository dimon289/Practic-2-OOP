// Клас Moderator, що спадкує NetworkParticipant та реалізує PublicationPlan
import { NetworkParticipant } from "./NetworkParticipant";
import { PublicationPlan } from "./PublicationPlan";

export class Moderator extends NetworkParticipant implements PublicationPlan {
  // Рівень доступу модератора
  private readonly accessLevel: number;

  constructor(id: number, name: string, accessLevel: number) {
    super(id, name);
    this.accessLevel = accessLevel;
  }

  getAccessLevel(): number {
    return this.accessLevel;
  }

  loginWithSSO(): void {
    console.log(`[SSO] Модератор ${this.getName()} увійшов через єдиний акаунт`);
  }

  configurePrivacy(): void {
    console.log(`[Приватність] Модератор ${this.getName()} налаштував параметри приватності`);
  }

  planPublication(text: string): void {
    console.log(`[Планування] Модератор ${this.getName()} запланував оголошення: "${text}"`);
  }

  reviewContent(postId: number): void {
    console.log(`[Перегляд] Модератор ${this.getName()} переглядає допис ID: ${postId}`);
  }

  provideExplanation(postId: number): void {
    console.log(`[Пояснення] Модератор ${this.getName()} надав пояснення щодо видалення допису ID: ${postId}`);
  }
}
