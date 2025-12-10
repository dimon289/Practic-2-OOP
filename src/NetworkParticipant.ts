// Абстрактний клас, що представляє учасника соціальної мережі
export abstract class NetworkParticipant {
  // Унікальний ідентифікатор учасника
  protected readonly id: number;
  // Ім'я учасника
  protected readonly name: string;

  constructor(id: number, name: string) {
    this.id = id;
    this.name = name;
  }

  // Геттер ідентифікатора
  getId(): number {
    return this.id;
  }

  // Геттер імені
  getName(): string {
    return this.name;
  }

  // Абстрактний метод для входу через єдиний акаунт (SSO)
  abstract loginWithSSO(): void;

  // Абстрактний метод для налаштування приватності
  abstract configurePrivacy(): void;
}
