import java.util.List;

// Модель сутності "Оголошення"
public class Advertisement {
    private int id;
    private String title;
    private String content;
    private User author;
    private Category category;
    private List<Tag> tags;
    private boolean isActive;

    public Advertisement(int id, String title, String content, User author, Category category, List<Tag> tags) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.category = category;
        this.tags = tags;
        this.isActive = true; // Активне за замовчуванням
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public User getAuthor() { return author; }
    public Category getCategory() { return category; }
    public boolean isActive() { return isActive; }
    
    // --- ОСЬ ВИПРАВЛЕННЯ ---
    public List<Tag> getTags() {
        return tags;
    }
    // -------------------------

    // Setter для деактивації
    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Заголовок: '" + title + '\'' +
               ", Автор: " + author.getUsername() +
               ", Категорія: " + category.getName() +
               ", Активне: " + (isActive ? "Так" : "Ні");
    }
}