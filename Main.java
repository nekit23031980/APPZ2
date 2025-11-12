import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// Рівень Presentation (UI): Консольний інтерфейс
public class Main {

    // UI використовує BLL
    private static BusinessLogic bll = new BusinessLogic();
    private static User currentUser;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Ласкаво просимо до Дошки Оголошень ---");

        // 1. Імітація входу
        simulateLogin();

        // 2. Головний цикл програми
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    viewAllAds();
                    break;
                case 2:
                    createAd();
                    break;
                case 3:
                    deactivateAd();
                    break;
                case 4:
                    deleteAd();
                    break;
                case 5:
                    viewMyAds();
                    break;
                // --- ЗМІНА: Додано новий пункт ---
                case 6:
                    simulateLogin(); // Просто викликаємо логін повторно
                    break;
                case 0:
                    running = false;
                    System.out.println("До побачення!");
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
        scanner.close();
    }

    private static void simulateLogin() {
        System.out.println("\n--- Зміна/Вхід користувача ---");
        System.out.println("Введіть ім'я користувача для входу (напр. 'ivan' або 'petro'):");
        String username = scanner.nextLine();
        currentUser = bll.findUser(username);

        if (currentUser == null) {
            System.out.println("Користувача не знайдено. Використовується 'ivan'.");
            currentUser = bll.findUser("ivan");
        }
        System.out.println("Ви увійшли як: " + currentUser.getUsername());
    }

    private static void printMenu() {
        System.out.println("\n--- Головне Меню (Ви увійшли як: " + currentUser.getUsername() + ") ---");
        System.out.println("1. Переглянути всі активні оголошення");
        System.out.println("2. Створити оголошення");
        System.out.println("3. Деактивувати моє оголошення");
        System.out.println("4. Видалити моє оголошення");
        System.out.println("5. Переглянути мої оголошення (активні та неактивні)");
        // --- ЗМІНА: Додано новий пункт ---
        System.out.println("6. Змінити користувача");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }

    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Невірний ввід
        }
    }

    // UI відповідає лише за ввід/вивід
    private static void viewAllAds() {
        System.out.println("\n--- Активні оголошення ---");
        List<Advertisement> ads = bll.getAllActiveAds();
        printAdsList(ads);
    }

    private static void viewMyAds() {
        System.out.println("\n--- Мої оголошення ---");
        List<Advertisement> ads = bll.getAdsByAuthor(currentUser.getId());
        printAdsList(ads);
    }

    private static void printAdsList(List<Advertisement> ads) {
        if (ads.isEmpty()) {
            System.out.println("Оголошень немає.");
        } else {
            for (Advertisement ad : ads) {
                // Використовуємо toString() з Advertisement, який вже добре форматований
                System.out.println(ad); 
            }
        }
    }


    // UI відповідає лише за ввід/вивід
    private static void createAd() {
        System.out.println("\n--- Створення нового оголошення ---");
        System.out.print("Введіть заголовок: ");
        String title = scanner.nextLine();
        System.out.print("Введіть текст: ");
        String content = scanner.nextLine();
        System.out.print("ID Категорії (1=Транспорт, 2=Нерухомість, 3=Легкові авто): ");
        int categoryId = Integer.parseInt(scanner.nextLine());

        System.out.print("Введіть ID тегів через кому (1=Терміново, 2=Торг, 3=Нове): ");
        String tagsInput = scanner.nextLine();
        
        List<Integer> tagIds = new ArrayList<>();
        if (!tagsInput.isBlank()) {
            String[] tagParts = tagsInput.split(",");
            for (String part : tagParts) {
                try {
                    tagIds.add(Integer.parseInt(part.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Помилковий ID тега: " + part);
                }
            }
        }

        bll.createAd(title, content, currentUser.getId(), categoryId, tagIds);
        System.out.println("Оголошення успішно створено!");
    }

    // UI відповідає лише за ввід/вивід
    private static void deactivateAd() {
        System.out.println("\n--- Деактивація оголошення ---");
        
        System.out.println("Ваші поточні оголошення:");
        viewMyAds(); // Покажемо користувачу його оголошення, щоб було легше обрати

        System.out.print("\nВведіть ID оголошення для деактивації: ");
        int adId = Integer.parseInt(scanner.nextLine());

        // UI викликає BLL для виконання логіки
        // Вимога: "деактивувати ... може тільки той користувач, який його додав"
        // Ця логіка реалізована всередині bll.deactivateAd
        boolean success = bll.deactivateAd(adId, currentUser.getId());

        if (success) {
            System.out.println("Оголошення " + adId + " деактивовано.");
        } else {
            System.out.println("Помилка: Оголошення не знайдено, або ви не є його автором.");
        }
    }

    // UI відповідає лише за ввід/вивід
    private static void deleteAd() {
        System.out.println("\n--- Видалення оголошення ---");

        System.out.println("Ваші поточні оголошення:");
        viewMyAds(); // Покажемо користувачу його оголошення

        System.out.print("\nВведіть ID оголошення для видалення: ");
        int adId = Integer.parseInt(scanner.nextLine());

        // UI викликає BLL для виконання логіки
        // Вимога: "Видалити оголошення ... може тільки той користувач, який його додав"
        // Ця логіка реалізована всередині bll.deleteAd
        boolean success = bll.deleteAd(adId, currentUser.getId());

        if (success) {
            System.out.println("Оголошення " + adId + " видалено.");
        } else {
            System.out.println("Помилка: Оголошення не знайдено, або ви не є його автором.");
        }
    }
}