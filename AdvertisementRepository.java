import java.util.ArrayList;
import java.util.List;
// import java.util.stream.Collectors; // <-- Цей рядок видалено, оскільки він не використовується

// Рівень DAL: Репозиторій для оголошень (імітація БД)
// Згідно, реалізація явна, без generic та інтерфейсів
public class AdvertisementRepository {

    // Імітація таблиці оголошень
    private static List<Advertisement> ads = new ArrayList<>();
    private static int nextId = 1;

    public List<Advertisement> getAll() {
        return new ArrayList<>(ads); // Повертаємо копію
    }

    public Advertisement getById(int id) {
        for (Advertisement ad : ads) {
            if (ad.getId() == id) {
                return ad;
            }
        }
        return null;
    }

    public void add(Advertisement ad) {
        // Імітація автоінкременту ID
        // В реальному EF це робиться автоматично
        Advertisement newAd = new Advertisement(
            nextId++, 
            ad.getTitle(), 
            ad.getContent(), 
            ad.getAuthor(), 
            ad.getCategory(), 
            ad.getTags()
        );
        ads.add(newAd);
    }

    // Метод update потрібен для деактивації
    public void update(Advertisement updatedAd) {
        for (int i = 0; i < ads.size(); i++) {
            if (ads.get(i).getId() == updatedAd.getId()) {
                ads.set(i, updatedAd); // Замінюємо старий об'єкт
                return;
            }
        }
    }

    public void delete(int id) {
        ads.removeIf(ad -> ad.getId() == id);
    }
}