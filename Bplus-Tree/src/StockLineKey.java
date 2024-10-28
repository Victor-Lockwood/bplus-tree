import java.util.Comparator;

public class StockLineKey {
    public final int date;
    public final String ticker;
    public final String marketId;

    public StockLineKey(int date, String ticker, String marketId) {
        this.date = date;
        this.ticker = ticker;
        this.marketId = marketId;

    }

}
