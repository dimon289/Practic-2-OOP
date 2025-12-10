// Клас ParentControl, що спадкує NetworkParticipant та реалізує PublicationPlan
import { NetworkParticipant } from "./NetworkParticipant";
import { PublicationPlan } from "./PublicationPlan";

export class ParentControl extends NetworkParticipant implements PublicationPlan {
  // Ліміт часу в хвилинах
  private readonly timeLimitMinutes: number;
  // Мінімальний дозволений вік
  private readonly ageRestriction: number;

  constructor(id: number, name: string, timeLimitMinutes: number, ageRestriction: number) {
    super(id, name);
    this.timeLimitMinutes = timeLimitMinutes;
    this.ageRestriction = ageRestriction;
  }

  getTimeLimit(): number {
    return this.timeLimitMinutes;
  }

  getAgeRestriction(): number {
    return this.ageRestriction;
  }

  loginWithSSO(): void {
    console.log(`[SSO] Батьківський контроль ${this.getName()} активовано через єдиний акаунт`);
  }

  configurePrivacy(): void {
    console.log(`[Приватність] Батьківський контроль ${this.getName()} налаштував параметри обмежень`);
  }

  planPublication(text: string): void {
    console.log(`[Планування] Батьківський контроль ${this.getName()} запланував огляд контенту: "${text}"`);
  }

  restrictViewing(userAge: number): void {
    if (userAge >= this.ageRestriction) {
      console.log(`[Обмеження] ${this.getName()}: користувач дозволений до перегляду (вік: ${userAge})`);
    } else {
      console.log(`[Обмеження] ${this.getName()}: перегляд ЗАБОРОНЕНИЙ (вік користувача: ${userAge}, мінімум: ${this.ageRestriction})`);
    }
  }

  checkTimeLimit(spentMinutes: number): void {
    if (spentMinutes <= this.timeLimitMinutes) {
      console.log(`[Час] ${this.getName()}: користувач в межах ліміту (витрачено: ${spentMinutes} хв, ліміт: ${this.timeLimitMinutes} хв)`);
    } else {
      console.log(`[Час] ${this.getName()}: ЧАС ВИТРАЧЕНО (витрачено: ${spentMinutes} хв, ліміт: ${this.timeLimitMinutes} хв)`);
    }
  }
}
