package progetto;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestoreFile {
    private static final String NOME_FILE = "anagrafica.csv";

    public static void salvaPersona(Persona p) {
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(NOME_FILE, true)))) {
            out.println(p.toCSV());
        } catch (IOException e) {
            System.err.println("Errore nel salvataggio: " + e.getMessage());
        }
    }

    public static List<Persona> caricaPersone() {
        List<Persona> lista = new ArrayList<>();
        File file = new File(NOME_FILE);
        if (!file.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String riga;
            while ((riga = br.readLine()) != null) {
                String[] parti = riga.split(";");
                if (parti.length == 3) {
                    lista.add(new Persona(parti[0], parti[1], parti[2]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
