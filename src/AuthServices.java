import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;


public class AuthServices {
    private static final String FILE_UTENTI = "users.txt";
    private static final String SEPARATORE = ";";

    public static String getSeparatore() {
        return SEPARATORE;
    }

    // Lettura utenti da file (username;nome;cognome;passwordHash)
    public static Utente[] leggiUtenti(String filePath) {
        List<Utente> lista = new ArrayList<>();


        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                String[] campi = line.split(SEPARATORE);
                if (campi.length == 4) {
                    Utente u = new Utente(campi[0].trim(), campi[1].trim(), campi[2].trim(), campi[3].trim());
                    lista.add(u);
                }
            }
        } catch (IOException e) {
            System.out.println("Errore nella lettura del file utenti: " + e.getMessage());
        }

        return lista.toArray(new Utente[0]);
    }


    // Restituisce l'utente se credenziali corrette, altrimenti null
    public static Utente login(String username, String password) {
        Utente[] utenti = leggiUtenti(FILE_UTENTI);
        String hashInserito = sha256(password);

        for (Utente u : utenti) {
            if (u.getUsername().equals(username) && u.getPasswordHash().equalsIgnoreCase(hashInserito)) {
                return u;
            }
        }

        return null;
    }


    // Calcola SHA-256
    public static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));


            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();


        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 non supportato", e);
        }
    }
}