/**
 * Used this example implementation to help structure these objects:
 * <a href="https://www.geeksforgeeks.org/java-program-to-implement-b-tree/">...</a>
 *
 * Every node has one more reference than it's keys (# of keys = # of refs - 1)
 * Internal nodes: k = # of keys, all keys in first child's subtree are less than the node's
 * first key.  All keys in ith child's subtree are between (i -1)th and ith keys
 *
 * Root has at least two children (TODO: Check for initial)
 * Every non-root internal node has at least floor(order/2) children
 * Every leaf contains at least floor(order/2) keys.
 * Every key from the the table appears in a leaf.
 *
 * Order is max number of references in a node (children in internal, data pointers in leaf).
 */
public class Tree {
    public TreeNode rootNode;

    public final int order;

    public Tree(int order) {
        this.order = order;
    }

    //Look at Matt Timmerman's answer: https://stackoverflow.com/questions/74595458/should-b-tree-nodes-contain-a-pointer-to-their-parent-c-implementation
    public void insert(StockLine stockLine) {

        //Set the root if it's not there
        if(this.rootNode == null) {
            this.rootNode = new LeafNode(order, stockLine, null, null);
            return;
        }

        TreeNode rootCandidate = null;
        //Root node is a leaf, just add the record in
        if(this.rootNode instanceof LeafNode) {
            rootCandidate = this.rootNode.addRecord(stockLine);
        } else {
            LeafNode leafToInsert = ((InternalNode) this.rootNode).findNode(stockLine.getNumericalDate());
            rootCandidate = leafToInsert.addRecord(stockLine);
        }

        if(rootCandidate != null) this.rootNode = rootCandidate;
    }
}