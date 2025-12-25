import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Custom class to store each row of stock data
class StockData {
    String date;
    double open, high, low, close;
    long volume;

    public StockData(String date, double open, double high, double low, double close, long volume) {
        this.date = date;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
        this.volume = volume;
    }
}

public class ReadCSVExample {

    public static void main(String[] args) {

        String csvFile = "StockDataBANKBARODA_1.csv";
        String line;
        List<StockData> stockList = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(csvFile));

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                // Skip header
                if (values[1].equalsIgnoreCase("Date")) {
                    continue;
                }

                String date = values[1];
                double open = Double.parseDouble(values[2]);
                double high = Double.parseDouble(values[3]);
                double low = Double.parseDouble(values[4]);
                double close = Double.parseDouble(values[5]);
                long volume = Long.parseLong(values[6]);

                StockData data = new StockData(date, open, high, low, close, volume);
                stockList.add(data);
            }

            br.close();

            // Processing historical data
            double maxClose = Double.MIN_VALUE;
            double minClose = Double.MAX_VALUE;
            double maxOpen = Double.MIN_VALUE;
            double minOpen = Double.MAX_VALUE;

            for (StockData s : stockList) {

                // Highest closing
                if (s.close > maxClose) {
                    maxClose = s.close;
                }

                // Lowest closing
                if (s.close < minClose) {
                    minClose = s.close;
                }

                // Highest opening
                if (s.open > maxOpen) {
                    maxOpen = s.open;
                }

                // Lowest opening
                if (s.open < minOpen) {
                    minOpen = s.open;
                }
            }

            System.out.println("Total Records Read: " + stockList.size());
            System.out.println("Highest Closing Price: " + maxClose);
            System.out.println("Lowest Closing Price : " + minClose);
            System.out.println("Highest Opening Price: " + maxOpen);
            System.out.println("Lowest Opening Price : " + minOpen);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Number formatting error! Please check CSV values.");
        }
    }
}