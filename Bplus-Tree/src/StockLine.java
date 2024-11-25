
//Grabbed from project 1: https://github.com/Victor-Lockwood/CSC365-Project-1

public class StockLine {
    private String stringDate;
    public String getStringDate() { return this.stringDate; }
    private int numericalDate = -1;
    public int getNumericalDate() { return this.numericalDate; }

    public String ticker;
    public String marketId;
    public double low;
    public double open;
    public double volume;
    public double high;
    public double close;
    public double adjustedClose;

    public StockLineKey key;

    public StockLine(){}
    public StockLine(int number){ this.numericalDate = number; }
    public StockLine(int number, String ticker, String marketid) {
        this.numericalDate = number;
        this.ticker = ticker;
        this.marketId = marketid;

        this.key = new StockLineKey(this.numericalDate, this.ticker, this.marketId);
    }

    public StockLine(String date, double low, double open, double volume, double high, double close, double adjustedClose, String ticker, String marketId) {
        this.stringDate = date;
        this.numericalDate = intDateFromDateString(this.stringDate);
        this.low = low;
        this.open = open;
        this.volume = volume;
        this.high = high;
        this.close = close;
        this.adjustedClose = adjustedClose;
        this.ticker = ticker;
        this.marketId = marketId;

        this.key = new StockLineKey(this.numericalDate, this.ticker, this.marketId);
    }

    /**
     * Reformat the date to an integer for easier comparison.
     * @param dateString Date string to be reformatted.  Expects DD-MM-YYYY
     * @return Integer representation of the date.
     */
    public static int intDateFromDateString(String dateString) {
        int date = -1;

        if(dateString == null || dateString.isEmpty()) return date;

        String[] dateParts = dateString.split("-");

        if(dateParts.length < 3) {
            dateParts = dateString.split("/");
            System.out.println("Date format is DD/MM/YYYY");
        }

        String reformattedDate = "";
        if(dateParts[2].length() == 4) {
            //DD-MM-YYYY
            reformattedDate = dateParts[2] + dateParts[1] + dateParts[0];
            date = Integer.parseInt(reformattedDate);
        } else {
            //Sanity check.  Seems to be fine but you never know.
            System.out.println("New date format to cover: " + dateString);
        }

        return date;
    }

    public String toCsvString() {
        return  this.marketId + "," +
                this.ticker.toUpperCase() + "," +
                this.stringDate + "," +
                this.numericalDate + "," +
                this.open + "," +
                this.adjustedClose + "," +
                this.low + "," +
                this.high + "," +
                this.volume + "\n";
    }

    public String toString() {
        return
                "Ticker: " + this.ticker + "\n" +
                        "Market ID: " + this.marketId + "\n" +
                        "Date: " + this.getStringDate() + " (" + this.getNumericalDate() + ")\n" +
                        "Open: " + this.open + "\n" +
                        "Close: " + this.close + "\n" +
                        "Adjusted Close: " + this.adjustedClose + "\n" +
                        "Low: " + this.low + "\n" +
                        "High: " + this.high + "\n" +
                        "Volume: " + this.volume + "\n"
        ;
    }

}
