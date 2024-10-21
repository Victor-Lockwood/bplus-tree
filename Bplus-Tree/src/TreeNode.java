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
     * Keys for the children or data pointers.
     */
    ArrayList<Integer> keys;

    protected TreeNode(int order) {
        this.order = order;
        this.keys = new ArrayList<>();
        this.nextNode = null;
    }

    /**
     * Point nextNode to the given node.
     * @param node The node to point to.
     */
    public void setNextNode(TreeNode node) {
        this.nextNode = node;
    }

    public abstract void addRecord(StockLine stockLine);
}

