// Служба рекомендацій для користувачів
export class RecommendationService {
  private readonly recommendations: string[] = [
    "Цікава стаття про технології",
    "Популярна гра для мобільних пристроїв",
    "Навчальний курс з програмування",
    "Мотивуючий контент від впливових осіб",
    "Новини з вашої сфери інтересів"
  ];

  getRecommendations(userId: number): string[] {
    console.log(`[Рекомендації] Генерування рекомендацій для користувача ID: ${userId}`);
    const count = (userId % 3) + 2; // 2-4 рекомендацій
    return this.recommendations.slice(0, Math.min(count, this.recommendations.length));
  }
}
