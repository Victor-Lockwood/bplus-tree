import java.util.ArrayList;
import java.util.Collections;

/**
 * Used this example implementation to help structure these objects: <a href="https://www.geeksforgeeks.org/java-program-to-implement-b-tree/">...</a>
 */
public abstract class TreeNode {

    public final int order;

    /**
     * Points to the next node in the level.
     */
    public TreeNode nextNode;

    /**
     * Points to the parent up a level, if applicable.
     */
    public TreeNode parent;

    /**
     * Keys for the children or data pointers.
     */
    ArrayList<StockLineKey> keys;

    protected TreeNode(int order, TreeNode nextNode, TreeNode parent) {
        this.order = order;
        //Keep as size order so that we don't reallocate double the array, just check to see if keys.size() == order to know when to split
        this.keys = new ArrayList<>(order);
        this.nextNode = nextNode;
        this.parent = parent;
    }

    /**
     * Point nextNode to the given node.
     * @param node The node to point to.
     */
    public void setNextNode(TreeNode node) {
        this.nextNode = node;
    }

    public abstract TreeNode addRecord(StockLine stockLine);

    public static int getPositionFromNegative(int position) {
        return (-(position + 1));
    }
}

