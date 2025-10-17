import java.util.List;

public class BruteForcer {

    private final List<String> dizionario;
    private final long progressoStampaEvery;

    public BruteForcer(List<String> dizionario, long progressoStampaEvery) {
        this.dizionario = dizionario;
        this.progressoStampaEvery = progressoStampaEvery <= 0 ? 25000 : progressoStampaEvery;
    }


    public long run(Utente[] utenti, String targetUsername) {
        long totaleTentativi = 0;
        long start = System.currentTimeMillis();

        for (Utente u : utenti) {
            totaleTentativi = 0;
            if (targetUsername != null && !u.getUsername().equals(targetUsername)) continue;

            System.out.println("\n--> Attacco dizionario su: " + u.getCognome() + " " + u.getNome() + " [" + u.getUsername() + "]");
            boolean trovato = false;
            long tentativiPerUtente = 0;

            for (String parola : dizionario) {
                tentativiPerUtente++;
                totaleTentativi++;

                String h = AuthServices.sha256(parola);
                if (h.equalsIgnoreCase(u.getPasswordHash())) {
                    long tempo = System.currentTimeMillis() - start;
                    System.out.println("*** PASSWORD TROVATA per " + u.getUsername() + " -> '" + parola + "' (tentativi: " + tentativiPerUtente + ", tempo ms: " + tempo + ")");
                    trovato = true;
                    break;
                }

                if (totaleTentativi % progressoStampaEvery == 0) {
                    System.out.println("Tentativi totali: " + totaleTentativi);
                }
            }

            if (!trovato) {
                System.out.println("Password NON trovata per " + u.getUsername() + " (tentativi: " + tentativiPerUtente + ")");
            }

            // Se è stato richiesto solo un target, esci dopo il suo tentativo
            if (targetUsername != null) break;
        }

        long elapsed = System.currentTimeMillis() - start;
        System.out.println("\nFine attacco. Tentativi totali: " + totaleTentativi + ", tempo (ms): " + elapsed);
        return totaleTentativi;
    }
}