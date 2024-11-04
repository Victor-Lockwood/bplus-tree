import java.util.Comparator;

public class StockLineComparator implements Comparator<StockLineKey> {

    /**
     * Compare all three key components.
     * @param o1 the first object to be compared.
     * @param o2 the second object to be compared.
     * @return -1 if o1 is less than, 0 if equal to, and 1 if o1 is greater than o2.
     */
    @Override
    public int compare(StockLineKey o1, StockLineKey o2) {

        //Check dates
        if(o1.date < o2.date) {
            return -1;
        }
        if(o1.date > o2.date) {
            return 1;
        }

        //Then check tickers
        if(o1.ticker.compareTo(o2.ticker) < 0) {
            return -1;
        }
        if(o1.ticker.compareTo(o2.ticker) > 0) {
            return 1;
        }

        //Finally check market
        if(o1.marketId.compareTo(o2.marketId) < 0) {
            return -1;
        }
        if(o1.marketId.compareTo(o2.marketId) > 0) {
            return 1;
        }


        return 0;
    }

    /**
     * Compare only date.
     * @param o1 the first object to be compared.
     * @param o2 the second object to be compared.
     * @return -1 if o1 is less than, 0 if equal to, and 1 if o1 is greater than o2.
     */
    public int compareDate(StockLineKey o1, StockLineKey o2) {

        //Check dates
        if(o1.date < o2.date) {
            return -1;
        }
        if(o1.date > o2.date) {
            return 1;
        }

        return 0;
    }

    /**
     * Compare only date and ticker.
     * @param o1 the first object to be compared.
     * @param o2 the second object to be compared.
     * @return -1 if o1 is less than, 0 if equal to, and 1 if o1 is greater than o2.
     */
    public int compareDateAndTicker(StockLineKey o1, StockLineKey o2) {

        int dateResult = compareDate(o1, o2);
        if(dateResult != 0) return dateResult;

        //Then check tickers
        if(o1.ticker.compareTo(o2.ticker) < 0) {
            return -1;
        }
        if(o1.ticker.compareTo(o2.ticker) > 0) {
            return 1;
        }

        return 0;
    }

    /**
     * Compare only date and marketId.
     * @param o1 the first object to be compared.
     * @param o2 the second object to be compared.
     * @return -1 if o1 is less than, 0 if equal to, and 1 if o1 is greater than o2.
     */
    public int compareDateAndMarket(StockLineKey o1, StockLineKey o2) {

        int dateResult = compareDate(o1, o2);
        if(dateResult != 0) return dateResult;

        //Then check tickers
        if(o1.marketId.compareTo(o2.marketId) < 0) {
            return -1;
        }
        if(o1.marketId.compareTo(o2.marketId) > 0) {
            return 1;
        }

        return 0;
    }
}
