import jdk.jshell.spi.ExecutionControl;

import java.util.ArrayList;
import java.util.Collections;


public class LeafNode extends TreeNode {
    ArrayList<StockLine> dataPointers;



    public LeafNode(int order, StockLine stockLine, TreeNode nextNode, TreeNode parent) {
        super(order, nextNode, parent);

        this.dataPointers = new ArrayList<>(order);

        this.keys.add(stockLine.getNumericalDate());
        this.dataPointers.add(stockLine);
    }

    /**
     * Add a record at the leaf level
     * @param stockLine Stockline to insert
     */
    public void addRecord(StockLine stockLine) {

        //Find the spot for the key, insert it
        //TODO: Handle duplicates - go by ticker, then market id.  Walk back and find first instance
        //I want to keep using the collections api because the returned position works for both the key
        //and pointer
        int position = Collections.binarySearch(keys, stockLine.getNumericalDate());

        if(position < 0) position = TreeNode.getPositionFromNegative(position);
        int pointerPosition = position;

        if(position == keys.size()) {
            //Key not in the list and greater than the other values
            keys.add(stockLine.getNumericalDate());
            dataPointers.add(stockLine);
        } else {
            //Stick the record in the appropriate position
            keys.add(position, stockLine.getNumericalDate());
            dataPointers.add(pointerPosition, stockLine);
        }

        //Handle a split after insert
        if(this.dataPointers.size() == order) {
            //TODO: Need to split
            splitNode();
        }


    }

    //TODO: Fill this out
    public void splitNode() {

    }
}