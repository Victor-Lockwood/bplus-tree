import java.util.ArrayList;
import java.util.Collections;

public class InternalNode extends TreeNode {

    /**
     * Child nodes of this node.
     */
    public ArrayList<TreeNode> children;

    public InternalNode(int order, TreeNode nextNode, TreeNode parent) {
        super(order, nextNode, parent);

        this.children = new ArrayList<>(order);
    }


    public LeafNode findNode(int key) {
        //TODO: Does not guarantee which key will be found if there are duplicates, may cause problems
        int position = Collections.binarySearch(this.keys, key);

        if(position < 0) {
            //Key not in list, convert position
            //This position will tell us the key of the next size up
            position = -(position + 1);
        }
//        if (position == this.keys.size()) {
//            //All elements less than key.  More references than keys, so position should actually be correct here
//
//        }

        //Note to self: Shifting of keys doesn't happen here - we just want the node

        TreeNode child = children.get(position);

        if(child instanceof LeafNode) return (LeafNode) child;
        return ((InternalNode) child).findNode(key);
    }

    public void addRecord(StockLine stockLine) {
        LeafNode leaf = findNode(stockLine.getNumericalDate());
        leaf.addRecord(stockLine);
    }
}