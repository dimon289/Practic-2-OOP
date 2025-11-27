// Клас для представлення публікації у соціальній мережі
public class Post {
    // Унікальний ідентифікатор публікації
    private int id;
    // Текстовий вміст публікації
    private String text;
    // Колекція коментарів до публікації (композиція)
    private java.util.List<Comment> comments;

    // Конструктор для ініціалізації публікації
    public Post(int id, String text) {
        this.id = id;
        this.text = text;
        this.comments = new java.util.ArrayList<>();
    }

    // Геттер для отримання ідентифікатора
    public int getId() {
        return id;
    }

    // Геттер для отримання тексту
    public String getText() {
        return text;
    }

    // Геттер для отримання коментарів
    public java.util.List<Comment> getComments() {
        return comments;
    }

    // Метод для додавання коментаря (композиція)
    public void addComment(Comment comment) {
        comments.add(comment);
        System.out.println("[Коментар] До публікації ID " + id + " додано коментар: " + comment.getText());
    }

    // Метод для видалення публікації
    public void delete() {
        System.out.println("[Видалення] Публікація ID " + id + " видалена");
    }

    // Метод для виведення інформації про публікацію
    public void display() {
        System.out.println("[Публікація] ID: " + id + " | Текст: \"" + text + "\" | Коментарів: " + comments.size());
    }
}
