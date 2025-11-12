import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Рівень BLL: Основний функціонал застосування
public class BusinessLogic {

    // BLL напряму використовує DAL, як дозволено для "задовільно" 
    private AdvertisementRepository adRepo = new AdvertisementRepository();
    private UserRepository userRepo = new UserRepository();

    // Імітація завантаження довідників
    public Category getCategoryById(int id) {
        // --- ЗМІНА: Імітація підкатегорій ---
        if (id == 1) return new Category(1, "Транспорт", null);
        if (id == 2) return new Category(2, "Нерухомість", null);
        if (id == 3) return new Category(3, "Легкові авто", 1); // Підкатегорія "Транспорту"
        return null; // Або повертати категорію за замовчуванням
    }

    public List<Tag> getTagsByIds(List<Integer> ids) {
        // Для простоти повертаємо заглушки
        List<Tag> tags = new ArrayList<>();
        if (ids.contains(1)) tags.add(new Tag(1, "Терміново"));
        if (ids.contains(2)) tags.add(new Tag(2, "Торг"));
        if (ids.contains(3)) tags.add(new Tag(3, "Нове"));
        return tags;
    }
    
    public User findUser(String username) {
        return userRepo.getByUsername(username);
    }

    public List<Advertisement> getAllActiveAds() {
        // Фільтруємо лише активні
        return adRepo.getAll().stream()
                .filter(Advertisement::isActive)
                .collect(Collectors.toList());
    }

    // --- ЗМІНА: Новий метод для перегляду "моїх" оголошень ---
    public List<Advertisement> getAdsByAuthor(int authorId) {
        return adRepo.getAll().stream()
                .filter(ad -> ad.getAuthor().getId() == authorId)
                .collect(Collectors.toList());
    }
    
    public Advertisement getAdById(int id) {
        return adRepo.getById(id);
    }

    // --- ЗМІНА: Метод тепер приймає список ID тегів ---
    public void createAd(String title, String content, int authorId, int categoryId, List<Integer> tagIds) {
        User author = userRepo.getById(authorId);
        Category category = getCategoryById(categoryId);
        // Використовуємо передані ID тегів
        List<Tag> tags = getTagsByIds(tagIds); 

        if (author != null && category != null) {
            Advertisement ad = new Advertisement(0, title, content, author, category, tags);
            adRepo.add(ad);
        }
    }

    /**
     * Деактивація оголошення.
     * Реалізує бізнес-вимогу: "деактивувати оголошення може тільки той
     * користувач, який його додав".
     *
     * @param adId ID оголошення
     * @param currentUserId ID користувача, що намагається деактивувати
     * @return true, якщо вдалося, false - якщо ні (немає прав)
     */
    public boolean deactivateAd(int adId, int currentUserId) {
        Advertisement ad = adRepo.getById(adId);
        
        if (ad == null) {
            return false; // Оголошення не знайдено
        }

        // Перевірка бізнес-правила
        if (ad.getAuthor().getId() != currentUserId) {
            return false; // Немає прав
        }

        ad.setActive(false);
        adRepo.update(ad);
        return true;
    }

    /**
     * Видалення оголошення.
     * Реалізує бізнес-вимогу: "Видалити оголошення... може тільки той
     * користувач, який його додав".
     *
     * @param adId ID оголошення
     * @param currentUserId ID користувача, що намагається видалити
     * @return true, якщо вдалося, false - якщо ні (немає прав)
     */
    public boolean deleteAd(int adId, int currentUserId) {
        Advertisement ad = adRepo.getById(adId);
        
        if (ad == null) {
            return false; // Оголошення не знайдено
        }

        // Перевірка бізнес-правила
        if (ad.getAuthor().getId() != currentUserId) {
            return false; // Немає прав
        }

        adRepo.delete(adId);
        return true;
    }
}