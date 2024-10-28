import jdk.jshell.spi.ExecutionControl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class LeafNode extends TreeNode {
    ArrayList<StockLine> dataPointers;



    public LeafNode(int order, StockLine stockLine, TreeNode nextNode, TreeNode parent) {
        super(order, nextNode, parent);

        this.dataPointers = new ArrayList<>(order);

        this.keys.add(stockLine.getNumericalDate());
        this.dataPointers.add(stockLine);
    }

    public LeafNode(int order, TreeNode nextNode, TreeNode parent, ArrayList<Integer> keys, ArrayList<StockLine> stockLines) {
        super(order, nextNode, parent);

        this.dataPointers = new ArrayList<>(order);

        this.keys.addAll(keys);
        this.dataPointers.addAll(stockLines);
    }

    /**
     * Add a record at the leaf level
     * @param stockLine Stockline to insert
     */
    public TreeNode addRecord(StockLine stockLine) {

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
            return splitNode();
        }


        return null;
    }

    /**
     * Split the node, then add the minimum of the newly created second node into the parent.
     * If the parent doesn't exist, create a new one as an InternalNode.
     * @return Null if a parent exists, the new parent otherwise.
     */
    public InternalNode splitNode() {
        int keySize = this.keys.size();
        int halfKeySize = keySize/2;

        //Copy second half of array lists, put them in a new leaf
        //fromIndex is inclusive, toIndex is exclusive
        LeafNode newLeaf = new LeafNode(this.order, null, null, new ArrayList<>(this.keys.subList(halfKeySize, keySize)), new ArrayList<>(this.dataPointers.subList(halfKeySize, keySize)));
        this.nextNode = newLeaf;

        //Halve this leaf's list
        this.keys = new ArrayList<>(this.keys.subList(0, halfKeySize));
        this.dataPointers = new ArrayList<>(this.dataPointers.subList(0, halfKeySize));

        if(this.parent == null) {
            //This leaf is the root
            InternalNode newParent = new InternalNode(this.order, null, null, this, newLeaf, newLeaf.keys.get(0));
            this.parent = newParent;
            newLeaf.parent = newParent;

            return newParent;
        } else {
            return (InternalNode) ((InternalNode)this.parent).insertValue(newLeaf, newLeaf.keys.get(0));
        }

    }
}