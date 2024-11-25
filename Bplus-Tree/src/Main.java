import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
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


    static final Integer threshold = 250000;

    static ArrayList<StockLine> stockLineSearchList = new ArrayList<>(10);

    static boolean isVerbose = false;
    static int numberOfInsertedStockLines = 0;

    public static void loadData(List<String> csvList, String directoryPath, String marketId, boolean verbose, Tree tree, Boolean dumpData) throws IOException {
        Random random = new Random();

        FileWriter csvOutputFile = null;
        if(dumpData) {
            csvOutputFile = new FileWriter(marketId + ".csv");
            csvOutputFile.write("marketID" + "," +
                    "ticker" + "," +
                    "string_date" + "," +
                    "number_date" + "," +
                    "open" + "," +
                    "adjusted_close" + "," +
                    "low" + "," +
                    "high" + "," +
                    "volume" + "\n"
            );
        }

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
                        System.out.println(stockLine);
                    }

                    if(dumpData) {
                        csvOutputFile.write(stockLine.toCsvString());
                    }

                    if(tree != null) {
                        tree.insert(stockLine);
                        numberOfInsertedStockLines++;

                        int randomNumber = random.nextInt(threshold + 1);
                        if(randomNumber == 100 && stockLineSearchList.size() < 10) stockLineSearchList.add(stockLine);
                    }

                }

            }

        }
        if(dumpData) {
            csvOutputFile.close();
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

    /**
     * Load the CSVs, dump the cleaned data into new ones.
     * @throws IOException
     */
    public static void dumpCleanedData() throws IOException {
        System.out.println("Loading forbes data.");
        loadData(getCsvNames(FORBES_PATH), FORBES_PATH, FORBES_ID, false, null, true);
        System.out.println("Forbes data loaded.");
        System.out.println("Loading SP500.");
        loadData(getCsvNames(SP500_PATH), SP500_PATH, SP500_ID, false, null, true);
        System.out.println("SP500 data loaded.");
        System.out.println("Loading NASDAQ.");
        loadData(getCsvNames(NASDAQ_PATH), NASDAQ_PATH, NASDAQ_ID, false, null, true);
        System.out.println("Loading NYSE.");
        loadData(getCsvNames(NYSE_PATH), NYSE_PATH, NYSE_ID, false, null, true);
        System.out.println("NYSE data loaded.");
    }

    public static void main(String[] args) throws IOException {

//        StockLine stockLine = new StockLine(1, "b", "a");
//        StockLine stockLine1 = new StockLine(1, "a", "a");
//        StockLine stockLine2 = new StockLine(1, "a", "a");
//        StockLine stockLine3 = new StockLine(1, "b", "a");
//        StockLine stockLine4 = new StockLine(1, "a", "a");
//        StockLine stockLine5 = new StockLine(9, "a", "a");
//        StockLine stockLine6 = new StockLine(13, "a", "a");
//        StockLine stockLine7 = new StockLine(15, "a", "a");
//        StockLine stockLine8 = new StockLine(10, "a", "a");
//        StockLine stockLine9 = new StockLine(11, "a", "a");
//        StockLine stockLine10 = new StockLine(12, "a", "a");
//
//        StockLine uninserted = new StockLine(100, "a", "a");
//
//        Tree tree = new Tree(4);
//        tree.insert(stockLine);
//        tree.insert(stockLine1);
//        tree.insert(stockLine2);
//        tree.insert(stockLine3);
//        tree.insert(stockLine4);
//        tree.insert(stockLine5);
//        tree.insert(stockLine6);
//        tree.insert(stockLine7);
//        tree.insert(stockLine8);
//        tree.insert(stockLine9);
//        tree.insert(stockLine10);
//
//        LeafNode foundNode = tree.search(stockLine.key);
//        System.out.println("Found key " + stockLine.key + " in node " + foundNode);
//        //foundNode.printStockLines();
//
//        LeafNode badNode = tree.search(uninserted.key);
//        System.out.println("Need breakpoint");

        Tree tree = new Tree(10);
        System.out.println("Loading forbes data.");
        loadData(getCsvNames(FORBES_PATH), FORBES_PATH, FORBES_ID, false, tree, false);
        System.out.println("Forbes data loaded.");
        System.out.println("Loading SP500.");
        loadData(getCsvNames(SP500_PATH), SP500_PATH, SP500_ID, false, tree, false);
        System.out.println("SP500 data loaded.");
        System.out.println("Loading NASDAQ.");
        loadData(getCsvNames(NASDAQ_PATH), NASDAQ_PATH, NASDAQ_ID, false, tree, false);
        System.out.println("Loading NYSE.");
        loadData(getCsvNames(NYSE_PATH), NYSE_PATH, NYSE_ID, false, tree, false);
        System.out.println("NYSE data loaded.");

        System.out.println("Number of inserted stock lines: " + numberOfInsertedStockLines);
        boolean result = tree.dataInOrder();
        System.out.println("Data in order: " + result);

        System.out.println("\n--------------------ALL KEYS----------------------");
        System.out.println("Searching through randomly populated list - all keys.");
        for(StockLine stockLine: stockLineSearchList) {
            ArrayList<LeafNode> searchNodes = tree.search(stockLine.key, false, false, false);

            if(searchNodes.isEmpty()) {
                System.out.println("StockLine with key " + stockLine.key + " not found.");
            } else {
                if(searchNodes.size() > 1) System.out.println("Unique key found in more than one leaf...");
                System.out.println("StockLine with key " + stockLine.key + " found in node " + searchNodes.get(0) + ".");
            }
        }

        StockLine searchTest = stockLineSearchList.get(0);

        System.out.println("\n--------------------DATE ONLY----------------------");
        System.out.println("Searching for only records with date " + searchTest.getNumericalDate() + "(" + searchTest.getStringDate() + ").");
        ArrayList<LeafNode> searchNodes = tree.search(searchTest.key, true, false, false);

        if(searchNodes.isEmpty()) {
            System.out.println("StockLine with key " + searchTest.getNumericalDate() + " not found.");
        } else {
            System.out.println("Found following leaves: ");
            for(LeafNode leaf: searchNodes) {
                System.out.println(leaf);
                for(StockLineKey key: leaf.keys) {
                    System.out.println("    -   Key: " + key);
                }
            }
        }

        System.out.println("\n--------------------DATE AND TICKER----------------------");
        System.out.println("Searching for only records with date and ticker " + searchTest.getNumericalDate() + "(" + searchTest.getStringDate() + ") " + searchTest.ticker);
        searchNodes.clear();
        searchNodes = tree.search(searchTest.key, false, true, false);

        if(searchNodes.isEmpty()) {
            System.out.println("StockLine with keys " + searchTest.getNumericalDate() + " - " + searchTest.ticker + " not found.");
        } else {
            System.out.println("Found following leaves: ");
            for(LeafNode leaf: searchNodes) {
                System.out.println(leaf);
                for(StockLineKey key: leaf.keys) {
                    System.out.println("    -   Key: " + key);
                }
            }
        }

        System.out.println("\n--------------------DATE AND MARKET ID----------------------");
        System.out.println("Searching for only records with date and marketId " + searchTest.getNumericalDate() + "(" + searchTest.getStringDate() + ") " + searchTest.marketId);
        searchNodes.clear();
        searchNodes = tree.search(searchTest.key, false, false, true);

        if(searchNodes.isEmpty()) {
            System.out.println("StockLine with keys " + searchTest.getNumericalDate() + " - " + searchTest.marketId + " not found.");
        } else {
            System.out.println("Found following leaves: ");
            for(LeafNode leaf: searchNodes) {
                System.out.println(leaf);
                for(StockLineKey key: leaf.keys) {
                    System.out.println("    -   Key: " + key);
                }
            }
        }

        System.out.println("\n--------------------SEARCH FOR NONEXISTENT KEY----------------------");
        StockLine dummyStockLine = new StockLine(1, "b", "a");

        ArrayList<LeafNode> dummySearch = tree.search(dummyStockLine.key, false, false, false);

        if(dummySearch.isEmpty()) {
            System.out.println("Dummy stock line " + dummyStockLine.key + " not found in tree (this is expected and correct).");
        } else {
            System.out.println("Dummy stock line " + dummyStockLine.key + " found in node " + dummySearch +"; unexpected and incorrect.");
        }

        System.out.println("\n--------------------SEARCH FOR NONEXISTENT KEY - TODAY'S DATE ----------------------");
        StockLine dummyStockLine2 = new StockLine(20241110, "AAPL", "nasdaq");

        ArrayList<LeafNode> dummySearch2 = tree.search(dummyStockLine2.key, false, false, false);

        if(dummySearch.isEmpty()) {
            System.out.println("Dummy stock line " + dummyStockLine2.key + " not found in tree (this is expected and correct).");
        } else {
            System.out.println("Dummy stock line " + dummyStockLine2.key + " found in node " + dummySearch2 +"; unexpected and incorrect.");
        }

        System.out.println("\n--------------------SEARCH FOR NONEXISTENT KEY - TODAY'S DATE (DATE ONLY) ----------------------");

        dummySearch2.clear();
        dummySearch2 = tree.search(dummyStockLine2.key, true, false, false);

        if(dummySearch.isEmpty()) {
            System.out.println("Dummy stock line " + dummyStockLine2.key + " not found in tree (this is expected and correct).");
        } else {
            System.out.println("Dummy stock line " + dummyStockLine2.key + " found in node " + dummySearch2 +"; unexpected and incorrect.");
        }

    }
}