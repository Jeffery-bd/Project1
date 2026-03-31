import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CSVToWebDynamic {
    public static void main(String[] args) {
        String csvFile = "data.csv";
        String htmlFile = "output.html";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile));
             FileWriter writer = new FileWriter(htmlFile)) {

            String line;
            boolean isHeader = true;
            int totalAge = 0, count = 0, maxAge = Integer.MIN_VALUE, minAge = Integer.MAX_VALUE;
            StringBuilder tableRows = new StringBuilder();

            while ((line = br.readLine()) != null) {
                if (isHeader) { isHeader = false; continue; }

                String[] data = line.split(",");
                String name = data[0];
                int age = Integer.parseInt(data[1]);
                String country = data[2];

                totalAge += age;
                count++;
                if (age > maxAge) maxAge = age;
                if (age < minAge) minAge = age;

                tableRows.append("<tr><td>").append(name)
                        .append("</td><td>").append(age)
                        .append("</td><td>").append(country)
                        .append("</td></tr>");
            }

            double averageAge = (double) totalAge / count;

            // Write HTML
            writer.write("<html><body>");
            writer.write("<h2>CSV Data Analysis</h2>");
            writer.write("<p>Total Records: " + count + "</p>");
            writer.write("<p>Average Age: " + averageAge + "</p>");
            writer.write("<p>Maximum Age: " + maxAge + "</p>");
            writer.write("<p>Minimum Age: " + minAge + "</p>");

            writer.write("<table border='1'><tr><th>Name</th><th>Age</th><th>Country</th></tr>");
            writer.write(tableRows.toString());
            writer.write("</table>");

            writer.write("</body></html>");
            System.out.println("HTML output created: " + htmlFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}