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

    /**
     * Use when a split occurs and the leaf does not have a parent (it's the root)
     * @param order
     * @param nextNode
     * @param parent
     * @param firstLeaf
     * @param secondLeaf
     */
    public InternalNode(int order, TreeNode nextNode, TreeNode parent, LeafNode firstLeaf, LeafNode secondLeaf) {
        super(order, nextNode, parent);

        this.children = new ArrayList<>(order);

        //First leaf gets added to children first. First key value gets added to keys first, leaf gets added second to the first leaf
        this.children.add(firstLeaf);
        this.keys.add(secondLeaf.keys.get(0));
        this.children.add(secondLeaf);

        firstLeaf.parent = this;
        secondLeaf.parent = this;
    }


    /**
     * Find the leaf node to insert a key into.
     * @param key Key to check
     * @return
     */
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

    public void insertValue(TreeNode treeNode, int key) {
        int position = Collections.binarySearch(this.keys, key);
        //TODO: Handle those stupid duplicates

        if(position < 0) {
            //Key not in list, convert position
            //This position will tell us the key of the next size up
            position = -(position + 1);
        }

        if(position == keys.size()) {
            keys.add(key);
            children.add(treeNode);
        } else {
            keys.add(position, key);
            children.add(position, treeNode);
        }

        if(keys.size() == order) {
            //TODO: Split, trickle up
        }
    }

    public TreeNode addRecord(StockLine stockLine) {
        LeafNode leaf = findNode(stockLine.getNumericalDate());
        leaf.addRecord(stockLine);

        return null;
    }
}