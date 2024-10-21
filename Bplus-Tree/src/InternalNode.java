import java.util.ArrayList;
import java.util.Collections;

public class InternalNode extends TreeNode {

    /**
     * Child nodes of this node.
     */
    public ArrayList<TreeNode> children;

    public InternalNode(int order) {
        super(order);

        this.children = new ArrayList<>();
    }


    public LeafNode findNode(int key) {
        int position = Collections.binarySearch(this.keys, key);

        if(position < 0) {
            position = -(position + 1);
        } if (position == this.keys.size()) {
            position = this.children.size() - 1;
        }

        TreeNode child = children.get(position);

        if(child instanceof LeafNode) return (LeafNode) child;
        return ((InternalNode) child).findNode(key);
    }

    public void addRecord(StockLine stockLine) {
        LeafNode leaf = findNode(stockLine.getNumericalDate());
        leaf.addRecord(stockLine);
    }
}