// Клас Post представляє публікацію та композицію з Comment
import { Comment } from "./Comment";
import { RecommendationService } from "./RecommendationService";

export class Post {
  private readonly id: number;
  private readonly text: string;
  private readonly comments: Comment[] = [];

  constructor(id: number, text: string) {
    this.id = id;
    this.text = text;
  }

  getId(): number {
    return this.id;
  }

  getText(): string {
    return this.text;
  }

  getComments(): Comment[] {
    return this.comments;
  }

  addComment(comment: Comment): void {
    this.comments.push(comment);
    console.log(`[Коментар] До публікації ID ${this.id} додано коментар: ${comment.getText()}`);
  }

  delete(): void {
    console.log(`[Видалення] Публікація ID ${this.id} видалена`);
  }

  display(): void {
    console.log(`[Публікація] ID: ${this.id} | Текст: "${this.text}" | Коментарів: ${this.comments.length}`);
  }

  // Залежність: використання RecommendationService для отримання підказок
  requestRecommendations(service: RecommendationService, userId: number): void {
    const recs = service.getRecommendations(userId);
    console.log(`[Рекомендації] Для публікації ID ${this.id} користувачу ${userId} рекомендовано:`);
    recs.forEach((rec, idx) => console.log(`[Рекомендації]   ${idx + 1}. ${rec}`));
  }
}
