// Інтерфейс для планування публікацій
// Всі класи-учасники повинні реалізувати планування
export interface PublicationPlan {
  // Метод планування публікації з заданим текстом
  planPublication(text: string): void;
}
