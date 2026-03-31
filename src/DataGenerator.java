import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class DataGenerator {
    public static void main(String[] args) {
        String[] names = {"Peter", "Alex", "Baffour", "Sarah", "Amara", "Kofi", "Elena", "Hans", "Abena", "John", "Luca", "Sita", "Musa", "Yaw"};
        String[] countries = {"Ghana", "Nigeria", "UK", "Germany", "USA", "China", "India"};
        String[] depts = {"Engineering", "Marketing", "Sales", "HR", "Finance", "Legal"};
        String[] genders = {"Male", "Female"};

        Random random = new Random();

        try (FileWriter writer = new FileWriter("data.csv")) {
            writer.write("Name,Age,Country,Department,Gender,Phone\n"); // Header

            for (int i = 1; i <= 110; i++) {
                String name = names[random.nextInt(names.length)] + " " + i;
                int age = random.nextInt(45) + 18;
                String country = countries[random.nextInt(countries.length)];
                String dept = depts[random.nextInt(depts.length)];
                String gender = genders[random.nextInt(genders.length)];
                String phone = "024-" + (1000 + i) + "-" + (2000 + i);

                writer.write(String.format("%s,%d,%s,%s,%s,%s\n", name, age, country, dept, gender, phone));
            }
            System.out.println("Success! data.csv created with 110 records and 6 columns.");
        } catch (IOException e) { e.printStackTrace(); }
    }
}