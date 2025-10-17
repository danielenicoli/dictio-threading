import java.io.*;
import java.util.ArrayList;

public class DictionaryLoader {
    public static ArrayList<String> load(String dictPath) {
        ArrayList<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(dictPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                words.add(line);
            }
        } catch (IOException e) {
            System.out.println("Errore nella lettura del dizionario: " + e.getMessage());
        }
        return words;
    }
}