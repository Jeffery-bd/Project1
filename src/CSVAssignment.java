import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CSVAssignment {
    public static void main(String[] args) {
        String VALID_USERNAME = "Jeffery";
        String VALID_PASSWORD = "Elikem12";
        String filePath = "data.csv";
        String jsonPath = "data.json";

        int totalAge = 0, count = 0, maxAge = Integer.MIN_VALUE, minAge = Integer.MAX_VALUE;
        HashMap<String, Integer> countryCount = new HashMap<>();
        List<String> jsonPeopleRecords = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) { isHeader = false; continue; }
                String[] data = line.split(",");
                if (data.length < 3) continue;

                String name = data[0].trim();
                int age = Integer.parseInt(data[1].trim());
                String country = data[2].trim();

                count++;
                totalAge += age;
                if (age > maxAge) maxAge = age;
                if (age < minAge) minAge = age;

                countryCount.put(country, countryCount.getOrDefault(country, 0) + 1);
                jsonPeopleRecords.add(String.format("{\"name\":\"%s\", \"age\":%d, \"country\":\"%s\"}", name, age, country));
            }

            double averageAge = (count > 0) ? (double) totalAge / count : 0;
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            StringBuilder json = new StringBuilder();
            json.append("{\n  \"lastUpdated\": \"").append(timestamp).append("\",\n");
            json.append("  \"totalRecords\": ").append(count).append(",\n");
            json.append("  \"averageAge\": ").append(averageAge).append(",\n");
            json.append("  \"maxAge\": ").append(maxAge).append(",\n");
            json.append("  \"minAge\": ").append(minAge).append(",\n");
            json.append("  \"countryStats\": {");
            int c = 0;
            for (String country : countryCount.keySet()) {
                json.append("\"").append(country).append("\": ").append(countryCount.get(country));
                if (++c < countryCount.size()) json.append(", ");
            }
            json.append("},\n  \"people\": [\n    ");
            json.append(String.join(",\n    ", jsonPeopleRecords));
            json.append("\n  ]\n}");

            try (FileWriter writer = new FileWriter(jsonPath)) { writer.write(json.toString()); }
            System.out.println("Data Synced for Jeffery!");
        } catch (IOException e) { System.out.println("Error: data.csv missing."); }
    }
}