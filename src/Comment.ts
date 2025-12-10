// Клас Comment входить до композиції з Post
export class Comment {
  private readonly id: number;
  private readonly author: string;
  private text: string;

  constructor(id: number, author: string, text: string) {
    this.id = id;
    this.author = author;
    this.text = text;
  }

  getId(): number {
    return this.id;
  }

  getAuthor(): string {
    return this.author;
  }

  getText(): string {
    return this.text;
  }

  edit(newText: string): void {
    console.log(`[Редагування] Коментар ID ${this.id} від ${this.author} змінено на: "${newText}"`);
    this.text = newText;
  }

  display(): void {
    console.log(`[Коментар] ID: ${this.id} | Автор: ${this.author} | Текст: "${this.text}"`);
  }
}
