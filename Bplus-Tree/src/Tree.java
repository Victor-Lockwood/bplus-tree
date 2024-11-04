import java.util.ArrayList;

/**
 * Used this example implementation to help structure these objects:
 * <a href="https://www.geeksforgeeks.org/java-program-to-implement-b-tree/">...</a>
 *
 * Every node has one more reference than it's keys (# of keys = # of refs - 1)
 * Internal nodes: k = # of keys, all keys in first child's subtree are less than the node's
 * first key.  All keys in ith child's subtree are between (i -1)th and ith keys
 *
 * Root has at least two children
 * Every non-root internal node has at least floor(order/2) children
 * Every leaf contains at least floor(order/2) keys.
 * Every key from the the table appears in a leaf.
 *
 * Order is max number of references in a node (children in internal, data pointers in leaf).
 */
public class Tree {
    public TreeNode rootNode;

    StockLineComparator comparator;

    public final int order;

    public Tree(int order) {
        this.order = order;
        this.comparator = new StockLineComparator();
    }

    //Look at Matt Timmerman's answer: https://stackoverflow.com/questions/74595458/should-b-tree-nodes-contain-a-pointer-to-their-parent-c-implementation
    public void insert(StockLine stockLine) {

        //Set the root if it's not there
        if(this.rootNode == null) {
            this.rootNode = new LeafNode(order, stockLine, null, null, this.comparator);
            return;
        }

        TreeNode rootCandidate = null;
        //Root node is a leaf, just add the record in
        if(this.rootNode instanceof LeafNode) {
            rootCandidate = ((LeafNode)this.rootNode).addRecord(stockLine);
        } else {
            LeafNode leafToInsert = ((InternalNode) this.rootNode).findNode(stockLine.key);
            rootCandidate = leafToInsert.addRecord(stockLine);
        }

        if(rootCandidate != null) this.rootNode = rootCandidate;
    }

    /**
     * See if a value exists in the tree.
     * @param key StockLineKey to check for.
     * @return
     */
    public ArrayList<LeafNode> search(StockLineKey key, boolean date, boolean dateTicker, boolean dateMarket) {
        ArrayList<LeafNode> candidates = new ArrayList<>();
        LeafNode candidate = null;
        if(this.rootNode instanceof LeafNode) {
            if(checkIfKeyInLeaf((LeafNode) this.rootNode, key, this.comparator, date, dateTicker, dateMarket)) candidate = (LeafNode) this.rootNode;
        } else {
            candidate = ((InternalNode) this.rootNode).findNode(key);
        }


        while(candidate != null) {
            if(checkIfKeyInLeaf(candidate, key, this.comparator, date, dateTicker, dateMarket)) {
                candidates.add(candidate);
            } else {
                break;
            }

//            //Last key in the leaf is greater than the search key - end of the line
//            if(comparator.compare(candidate.keys.get(candidate.keys.size() - 1), key) > 0) break;
            candidate = (LeafNode) candidate.nextNode;
        }

        return candidates;
    }

    public LeafNode getMinimumLeaf() {
        if(this.rootNode instanceof LeafNode) return (LeafNode) this.rootNode;

        return ((InternalNode) this.rootNode).findNode(new StockLineKey(-1, "a", "a"));
    }

    public static boolean checkIfKeyInLeaf(LeafNode leaf, StockLineKey key, StockLineComparator comparator, boolean date, boolean dateTicker, boolean dateMarket) {
        for(StockLineKey nodeKey: leaf.keys) {
            if(date) {
                if(comparator.compareDate(key, nodeKey) == 0) return true;
            } else if(dateTicker) {
                if(comparator.compareDateAndTicker(key, nodeKey) == 0) return true;
            } else if(dateMarket) {
                if(comparator.compareDateAndMarket(key, nodeKey) == 0) return true;
            } else {
                if(comparator.compare(key, nodeKey) == 0) return true;
            }

        }
        return false;
    }

    public boolean dataInOrder() {
        LeafNode compareNode = getMinimumLeaf();
        int numberOfLeaves = 0;
        int numberOfKeys = 0;

        while(compareNode != null){
            numberOfLeaves++;
            for(int i = 0; i < compareNode.keys.size(); i++) {
                numberOfKeys++;
                if(i+1 < compareNode.keys.size()) {
                    if(comparator.compare(compareNode.keys.get(i), compareNode.keys.get(i+1)) > 0) return false;
                } else if(compareNode.nextNode != null && !compareNode.nextNode.keys.isEmpty()) {
                    if(comparator.compare(compareNode.keys.get(i), compareNode.nextNode.keys.get(0)) > 0) return false;
                }
            }
            compareNode = (LeafNode) compareNode.nextNode;
        }

        System.out.println("Number of leaves: " + numberOfLeaves);
        System.out.println("Number of keys: " + numberOfKeys);

        return true;
    }
}