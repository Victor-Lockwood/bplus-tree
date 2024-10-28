import java.util.Comparator;

public class StockLineComparator implements Comparator<StockLineKey> {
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
}
