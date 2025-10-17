import java.util.ArrayList;

public class Main {
    private static final String FILE_UTENTI = "users.txt";
    private static final String FILE_DICT = "dict.txt";
    private static final String TARGET_DEFAULT = null;

    public static void main(String[] args) {
        String utentiFile = args.length > 0 ? args[0] : FILE_UTENTI;
        String dictFile = args.length > 1 ? args[1] : FILE_DICT;
        String targetUser = args.length > 2 ? args[2] : TARGET_DEFAULT;

        System.out.println("File utenti: " + utentiFile);
        System.out.println("File dizionario: " + dictFile);
        if (targetUser != null) System.out.println("Target: " + targetUser);

        Utente[] utenti = AuthServices.leggiUtenti(utentiFile);
        if (utenti.length == 0) {
            System.out.println("Nessun utente letto in " + utentiFile);
            return;
        }

        ArrayList<String> dizionario = DictionaryLoader.load(dictFile);
        System.out.println("Utenti caricati: " + utenti.length + ", parole dizionario: " + dizionario.size());

        BruteForcer bf = new BruteForcer(dizionario, 25000);
        bf.run(utenti, targetUser);
    }
}