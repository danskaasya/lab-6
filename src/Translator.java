import java.util.HashMap;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Translator {
    private HashMap<String, String> dictionary;
    private static final String DICTIONARY_FILE = "dictionary.txt";
    
    public Translator() {
        dictionary = new HashMap<>();
        loadDictionary();
    }
    
    // Метод для додавання пар слів
    public void addWordPair(String englishWord, String ukrainianWord) {
        dictionary.put(englishWord.toLowerCase(), ukrainianWord);
        saveDictionary();
    }
    
    // Метод для перекладу отриманої фрази
    public String translatePhrase(String phrase) {
        if (phrase == null || phrase.trim().isEmpty()) {
            return "";
        }
        
        String[] words = phrase.split("\\s+");
        StringBuilder translatedPhrase = new StringBuilder();
        
        for (int i = 0; i < words.length; i++) {
            String word = words[i].toLowerCase();
            // Прибираємо розділові знаки для перевірки в словнику
            String cleanWord = word.replaceAll("[^a-zA-Zа-яА-ЯіІїЇєЄ]", "");
            
            if (dictionary.containsKey(cleanWord)) {
                String translation = dictionary.get(cleanWord);
                // Зберігаємо оригінальний регістр першої літери
                if (Character.isUpperCase(words[i].charAt(0))) {
                    translation = translation.substring(0, 1).toUpperCase() + 
                                  translation.substring(1);
                }
                translatedPhrase.append(translation);
            } else {
                // Якщо слова немає в словнику, залишаємо оригінал
                translatedPhrase.append(words[i]);
            }
            
            // Додаємо пробіл між словами (крім останнього)
            if (i < words.length - 1) {
                translatedPhrase.append(" ");
            }
        }
        
        return translatedPhrase.toString();
    }
    
    // Метод для отримання словника (для перевірки)
    public HashMap<String, String> getDictionary() {
        return dictionary;
    }
    
    // Метод для завантаження словника з файлу
    private void loadDictionary() {
        try {
            if (!Files.exists(Paths.get(DICTIONARY_FILE))) {
                return; // Файл не існує, словник залишається порожнім
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(DICTIONARY_FILE));
            String line;
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                int colonIndex = line.indexOf(':');
                if (colonIndex > 0 && colonIndex < line.length() - 1) {
                    String englishWord = line.substring(0, colonIndex).trim();
                    String ukrainianWord = line.substring(colonIndex + 1).trim();
                    if (!englishWord.isEmpty() && !ukrainianWord.isEmpty()) {
                        dictionary.put(englishWord.toLowerCase(), ukrainianWord);
                    }
                }
            }
            
            reader.close();
        } catch (IOException e) {
            System.err.println("Помилка при завантаженні словника: " + e.getMessage());
        }
    }
    
    // Метод для збереження словника у файл
    public void saveDictionary() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(DICTIONARY_FILE));
            
            for (HashMap.Entry<String, String> entry : dictionary.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
            
            writer.close();
        } catch (IOException e) {
            System.err.println("Помилка при збереженні словника: " + e.getMessage());
        }
    }
}

