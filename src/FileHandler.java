import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "data.txt";

    public static void saveToFile(ArrayList<Material> materials) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Material m : materials) {
                writer.write(m.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static ArrayList<Material> loadFromFile() {
        ArrayList<Material> materials = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                // Format: name – quantity tons – carbonFactor kgCO₂/ton – Total: x kg CO₂
                String[] parts = line.split(" – ");
                String name = parts[0];
                double quantity = Double.parseDouble(parts[1].split(" ")[0]);
                double carbonFactor = Double.parseDouble(parts[2].split(" ")[0]);

                Material m = new Material(name, quantity, carbonFactor);
                materials.add(m);
            }
        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }

        return materials;
    }
}

