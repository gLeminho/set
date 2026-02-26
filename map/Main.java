import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> candidates = new TreeMap<>();

        File path = new File("text.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                String name = fields[0];
                int votes = Integer.parseInt(fields[1]);

                if (candidates.containsKey(name)) {
                    Integer votesBefore = candidates.get(name);
                    candidates.put(name, votesBefore + votes);
                } else {
                    candidates.put(name, votes);
                }
                line = br.readLine();
            }

            candidates.entrySet().stream() // Transforma o mapa em um fluxo de dados
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()) // Ordena pelos votos Decrescente
                    .forEach(linha -> {
                        System.out.println(linha.getKey() + ", " + linha.getValue());
                    });

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

}
