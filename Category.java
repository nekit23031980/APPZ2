// Модель сутності "Категорія"
public class Category {
    private int id;
    private String name;
    // --- ЗМІНА: Додано для підтримки підкатегорій ---
    private Integer parentId; // Може бути null для категорій верхнього рівня

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
        this.parentId = null; // За замовчуванням
    }
    
    // --- ЗМІНА: Оновлений конструктор ---
    public Category(int id, String name, Integer parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    // --- ЗМІНА: Getter для parentId ---
    public Integer getParentId() {
        return parentId;
    }
}