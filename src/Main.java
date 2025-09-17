import java.io.*;

class InvalidProductDataException extends Exception {
    public InvalidProductDataException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        String inputFile = "products.csv";
        String outputFile = "filtered_products.csv";

        BufferedReader br = null;
        FileWriter fw = null;

        try {
            br = new BufferedReader(new FileReader(inputFile));
            fw = new FileWriter(outputFile);

            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 2) {
                        throw new InvalidProductDataException("Invalid row format: " + line);
                    }

                    String name = parts[0].trim();
                    double price;

                    try {
                        price = Double.parseDouble(parts[1].trim());
                    } catch (NumberFormatException e) {
                        throw new InvalidProductDataException("Invalid price in row: " + line);
                    }
                    if (price > 1000) {
                        fw.write(name + "," + price + "\n");
                    }
                } catch (InvalidProductDataException e) {
                    System.err.println("Skipping row -> " + e.getMessage());
                }
            }

            System.out.println("Products filtered successfully. Check " + outputFile);

        } catch (FileNotFoundException e) {
            System.err.println("Input file not found: " + inputFile);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null) br.close();
                if (fw != null) fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
