import java.util.ArrayList;
import java.util.Collections;

public class InternalNode extends TreeNode {

    /**
     * Child nodes of this node.
     */
    public ArrayList<TreeNode> children;

    public InternalNode(int order, TreeNode nextNode, TreeNode parent, StockLineComparator comparator) {
        super(order, nextNode, parent, comparator);

        this.children = new ArrayList<>(order);
    }

    /**
     * Use when a split occurs and the caller does not have a parent (it's the root).
     * @param order Order for the B+ tree.  Max number of children for a node.
     * @param nextNode Next node in the same level as this one.
     * @param parent Parent of this node, one level up.
     * @param firstNode First node from the split that called this.
     * @param secondNode Second node that resulted from the split that called this.
     */
    public InternalNode(int order, TreeNode nextNode, TreeNode parent, TreeNode firstNode, TreeNode secondNode, StockLineKey key, StockLineComparator comparator) {
        super(order, nextNode, parent, comparator);

        this.children = new ArrayList<>(order);

        //First leaf gets added to children first. First key value gets added to keys first, leaf gets added second to the first leaf
        this.children.add(firstNode);
        this.keys.add(key);
        this.children.add(secondNode);

        firstNode.parent = this;
        secondNode.parent = this;
    }

    public InternalNode(int order, TreeNode nextNode, TreeNode parent, ArrayList<StockLineKey> keys, ArrayList<TreeNode> children, StockLineComparator comparator) {
        super(order, nextNode, parent, comparator);

        this.children = new ArrayList<>(order);

        //First leaf gets added to children first. First key value gets added to keys first, leaf gets added second to the first leaf
        this.children.addAll(children);
        this.keys.addAll(keys);
    }


    /**
     * Find the leaf node to insert a key into.
     * @param key Key to check
     * @return
     */
    public LeafNode findNode(StockLineKey key) {
        //Binary search does not guarantee which key will be found if there are duplicates, but this shouldn't be an issue
        //because the key has all three necessary fields.
        int position = Collections.binarySearch(this.keys, key, this.comparator);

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

    public TreeNode insertValue(TreeNode treeNode, StockLineKey key) {
        int position = Collections.binarySearch(this.keys, key, this.comparator);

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
            children.add(position + 1, treeNode);
        }

        treeNode.parent = this;

        if(keys.size() == order) {
            return splitNode();
        }

        return null;
    }

    public InternalNode splitNode() {
        //In case of an odd number, we want the first half to be the larger half
        int keySize = this.keys.size();
        int halfKeySize = keySize - (keySize/2);

        int childrenSize = this.children.size();
        int halfChildren = childrenSize - (childrenSize/2);

        //Copy second half of array lists, put them in a new leaf
        //fromIndex is inclusive, toIndex is exclusive
        InternalNode newNode = new InternalNode(this.order, this.nextNode, null, new ArrayList<>(this.keys.subList(halfKeySize, keySize)), new ArrayList<>(this.children.subList(halfChildren, childrenSize)), this.comparator);
        this.nextNode = newNode;

        //Halve this leaf's list
        this.keys = new ArrayList<>(this.keys.subList(0, halfKeySize));
        this.children = new ArrayList<>(this.children.subList(0, halfChildren));

        StockLineKey middleKey;

        if(this.keys.size() > newNode.keys.size()) {
            //Get the last key of the first node
            middleKey = this.keys.get(halfKeySize - 1);
            this.keys.remove(halfKeySize - 1);
        } else {
            middleKey = newNode.keys.get(0);
            newNode.keys.remove(0);
        }

        if(this.parent == null) {
            //This leaf is the root
            InternalNode newParent = new InternalNode(this.order, null, null, this, newNode, middleKey, this.comparator);
            this.parent = newParent;
            newNode.parent = newParent;

            return newParent;
        } else {
            return (InternalNode) ((InternalNode)this.parent).insertValue(newNode, newNode.keys.get(0));
        }
        //return null;
    }

    public TreeNode addRecord(StockLine stockLine) {
        LeafNode leaf = findNode(stockLine.key);

        return leaf.addRecord(stockLine);
    }
}