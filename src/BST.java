public class BST {
    private TreeNode root;

    public void add(int item){
        if(root == null){
            root = new TreeNode(item);
            return;
        }
        addNext(item, root);
    }

    public void print(){
        printNext(root);
    }

    private void printNext(TreeNode current){
        if(current.left != null){
            printNext(current.left);
        }
        System.out.println(current.item);
        if(current.right != null){
            printNext(current.right);
        }
    }

    private void addNext(int item, TreeNode current){
        if(item < current.item){
            if(current.left == null){
                current.left = new TreeNode(item);
                return;
            }
            addNext(item, current.left);//рекурсия
        } else {
            if(current.right == null){
                current.right = new TreeNode(item);
                return;
            }
            addNext(item, current.right);
        }
    }

    private static class TreeNode{
        TreeNode(int item){
            this.item = item;
        }
        TreeNode(){}
        private int item;
        private TreeNode left;
        private TreeNode right;
    }



}
