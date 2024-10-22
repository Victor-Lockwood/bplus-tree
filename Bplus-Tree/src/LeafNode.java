import jdk.jshell.spi.ExecutionControl;

import java.util.ArrayList;


public class LeafNode extends TreeNode {
    ArrayList<StockLine> dataPointers;



    public LeafNode(int order, StockLine stockLine) {
        super(order);

        this.dataPointers = new ArrayList<>();

        this.keys.add(stockLine.getNumericalDate());
        this.dataPointers.add(stockLine);
    }

    public void addRecord(StockLine stockLine) {



        if(this.dataPointers.size() == order) {
            //TODO: Need to split
            splitNode();
        }


    }

    //TODO: Fill this out
    public void splitNode() {

    }
}