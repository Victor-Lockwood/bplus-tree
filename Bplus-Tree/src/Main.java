import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    //Constants for market IDs and directory paths.  Make sure IDs match directory names.

    static final String FORBES_ID = "forbes2000";
    static final String FORBES_PATH = "stock_market_data//" + FORBES_ID + "//csv//";

    static final String NASDAQ_ID = "nasdaq";
    static final String NASDAQ_PATH = "stock_market_data//" + NASDAQ_ID + "//csv//";

    static final String NYSE_ID = "nyse";
    static final String NYSE_PATH = "stock_market_data//" + NYSE_ID + "//csv//";

    static final String SP500_ID = "sp500";
    static final String SP500_PATH = "stock_market_data//" + SP500_ID + "//csv//";

    static boolean isVerbose = true;


    public static void loadData(List<String> csvList, String directoryPath, String marketId, boolean verbose) throws IOException {

        for(String csv: csvList) {

            //Strip out the .csv extension to get the ticker name.
            String ticker = csv.substring(0, csv.indexOf("."));

            //Grab all the lines from the CSV file
            //Snagged from here: https://www.baeldung.com/java-csv-file-array
            try(BufferedReader reader = Files.newBufferedReader(Paths.get(directoryPath +csv))) {

                String line = "";
                int lineCount = -1;
                while((line = reader.readLine()) != null) {
                    lineCount++;
                    if(lineCount == 0) continue;

                    List<String> contents = Arrays.asList(line.split(","));
                    //Malformed line
                    if(contents.size() != 7) {
                        if(isVerbose) {
                            System.out.println("Malformed line.  Throwing out record: " + line);
                            System.out.println("Ticker: " + ticker + "\nMarket ID: " + marketId);
                        }
                        continue;
                    }


                    StockLine stockLine;

                    try {
                        stockLine = new StockLine(
                                contents.get(0),
                                Double.parseDouble(contents.get(1)),
                                Double.parseDouble(contents.get(2)),
                                Double.parseDouble(contents.get(3)),
                                Double.parseDouble(contents.get(4)),
                                Double.parseDouble(contents.get(5)),
                                Double.parseDouble(contents.get(6)),
                                ticker,
                                marketId
                        );

                        if(stockLine.getNumericalDate() == -1) {
                            throw new MalformedDateException("Date was malformed.");
                        }
                    } catch (Exception e) {

                        //Someone put something stupid in the sheet, and we don't care about it.

                        if(isVerbose) {
                            System.out.println("Failed on " + ticker + " record in " + directoryPath);
                            System.out.println(e.getMessage());
                            System.out.println(line);
                            System.out.println(csv);
                            System.out.println("Throwing record out.");
                        }

                        continue;
                    }

                    if(verbose) {
                        System.out.println(
                                "Ticker: " + stockLine.ticker + "\n" +
                                "Market ID: " + stockLine.marketId + "\n" +
                                "Date: " + stockLine.getStringDate() + " (" + stockLine.getNumericalDate() + ")\n" +
                                "Open: " + stockLine.open + "\n" +
                                "Close: " + stockLine.close + "\n" +
                                "Adjusted Close: " + stockLine.adjustedClose + "\n" +
                                "Low: " + stockLine.low + "\n" +
                                "High: " + stockLine.high + "\n" +
                                "Volume: " + stockLine.volume + "\n"
                        );
                    }
                }

            }

        }
    }


    /**
     * Get this list of CSV names in the given directory.
     * @param directoryPath Path to directory to list the files for.
     * @return The names of the CSVs in the directory.
     */
    //Code from here: https://www.baeldung.com/java-list-directory-files
    public static List<String> getCsvNames(String directoryPath) {
        return Stream.of(Objects.requireNonNull(new File(directoryPath).listFiles()))
                .filter(file -> !file.isDirectory())
                .map(File::getName)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) throws IOException {
//        loadData(getCsvNames(FORBES_PATH), FORBES_PATH, FORBES_ID, true);

        StockLine stockLine = new StockLine(1);
        StockLine stockLine1 = new StockLine(4);
        StockLine stockLine2 = new StockLine(16);
        StockLine stockLine3 = new StockLine(20);
        StockLine stockLine4 = new StockLine(25);
        StockLine stockLine5 = new StockLine(9);
        StockLine stockLine6 = new StockLine(13);
        StockLine stockLine7 = new StockLine(15);
        StockLine stockLine8 = new StockLine(10);
        StockLine stockLine9 = new StockLine(11);
        StockLine stockLine10 = new StockLine(12);

        Tree tree = new Tree(4);
        tree.insert(stockLine);
        tree.insert(stockLine1);
        tree.insert(stockLine2);
        tree.insert(stockLine3);
        tree.insert(stockLine4);
        tree.insert(stockLine5);
        tree.insert(stockLine6);
        tree.insert(stockLine7);
        tree.insert(stockLine8);
        tree.insert(stockLine9);
        tree.insert(stockLine10);

        System.out.println("I just need a breakpoint");

    }
}