import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class readcsv {
    public static void main(String[] args) {
        String filePath = "StockDataBANKBARODA_1.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = br.readLine()) != null) {

                // Split the line by comma
                String[] values = line.split(",");

                // Print each value
                for (String val : values) {
                    System.out.print(val + "  ");
                }
                System.out.println();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}