import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            translator.saveDictionary();
        }));
        
        System.out.println("=== Перекладач з англійської на українську ===");
        if (!translator.getDictionary().isEmpty()) {
            System.out.println("Завантажено словник з файлу (" + translator.getDictionary().size() + " слів)");
        }
        
        System.out.println("\nНаповнення словника:");
        System.out.println("Введіть пари слів (англійське - українське) або 'stop' для завершення введення");
        
        // Наповнення словника з клавіатури
        while (true) {
            System.out.print("Введіть англійське слово (або 'stop' для завершення): ");
            String englishWord = scanner.nextLine().trim();
            
            if (englishWord.equalsIgnoreCase("stop")) {
                break;
            }
            
            if (englishWord.isEmpty()) {
                System.out.println("Помилка: слово не може бути порожнім!");
                continue;
            }
            
            System.out.print("Введіть український переклад: ");
            String ukrainianWord = scanner.nextLine().trim();
            
            if (ukrainianWord.isEmpty()) {
                System.out.println("Помилка: переклад не може бути порожнім!");
                continue;
            }
            
            translator.addWordPair(englishWord, ukrainianWord);
            System.out.println("Додано: " + englishWord + " -> " + ukrainianWord);
            System.out.println();
        }
        
        // Додаємо кілька базових слів для демонстрації
        if (translator.getDictionary().isEmpty()) {
            System.out.println("\nДодаємо базовий словник...");
            translator.addWordPair("hello", "привіт");
            translator.addWordPair("world", "світ");
            translator.addWordPair("java", "джава");
            translator.addWordPair("programming", "програмування");
            translator.addWordPair("computer", "комп'ютер");
            translator.addWordPair("language", "мова");
            translator.addWordPair("translate", "перекладати");
            translator.addWordPair("dictionary", "словник");
            System.out.println("Базовий словник додано!");
        }
        
        System.out.println("\n=== Переклад фраз ===");
        
        // Введення та переклад фраз
        while (true) {
            System.out.print("\nВведіть фразу англійською мовою (або 'exit' для виходу): ");
            String englishPhrase = scanner.nextLine().trim();
            
            if (englishPhrase.equalsIgnoreCase("exit")) {
                break;
            }
            
            if (englishPhrase.isEmpty()) {
                System.out.println("Помилка: фраза не може бути порожньою!");
                continue;
            }
            
            String ukrainianTranslation = translator.translatePhrase(englishPhrase);
            System.out.println("Переклад: " + ukrainianTranslation);
        }
        
        System.out.println("\nДякуємо за використання перекладача!");
        translator.saveDictionary(); // Останнє збереження перед завершенням
        scanner.close();
    }
}
