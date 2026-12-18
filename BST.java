public class BST {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insert(Node root, int val) {
        
        if (root == null) {
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            //left subtree

            insert(root.left, val);
        }

        else{
            root.right = insert(root.right, val);
        }

       return root  ;
    }

    public static  void inOrder(Node root){
        if(root == null){
            return;
        }
        inOrder(root.left);
        System.out.println(root.data+ "  ");
        inOrder(root.right);
    }

    public static boolean search(Node root, int key){
        if(root == null){
            return false;
        }
        if(root.data > key){
            return search(root.left, key);
        }
        else if(root.data < key){
            return search(root.right, key);
        }
        else if(root.data == key){
            return  true;
        }
        else{
            return false;
        }
    }

    public static Node delete (Node root, int val){
        if(root.data > val){
           root.left =  delete(root.left, val);
        }
        else if(root.data < val){
            root.right = delete(root.right, val);
        }
        // root.data == val and 
        //Case 1:
        if(root.left == null && root.right == null){
            return null; //since no child so it was supposed to retuen root, by giving null ultimately root becomes deleted
        }
        //Case2:
        if(root.left == null){
            return root.right; // if left is null then it was supposed to return the right by default
        }
        if(root.right == null){
            return root.left; // if right is null then it was supposed to return the right by default
        }

        //Case 3:

        Node IS = inOrderSuccessor(root.right);
        root.data = IS.data;
       root.right =  delete(root.right, IS.data);
       return  root;
    }

    public static Node inOrderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return  root;
    }

    public static void printInRange(Node root, int X, int Y){
        if(root == null){
            return;
        }
        if(root.data >= X && root.data <= Y){
            printInRange(root.left, X, Y);
            System.out.print(root.data + " ");
            printInRange(root.right, X, Y);
        }
        else if(root.data <= Y){
            printInRange(root.left, X, Y);
        }
        else{
            printInRange(root.right, X, Y);
        }
    }

    public static void main(String[] args) {
        int values[] = { 5, 1, 3, 4, 2, 7 };
        Node root = null;

        for(int i = 0; i<values.length; i++){
            root = insert(root, values[i]);
        }
        System.out.println("Insert: ");
       // insert(root, 34);
       System.out.println(" ");
        System.out.println("IN ORDER:     ");
        inOrder(root);
        System.out.println(" ");

        if(search(root, 1)){
            System.out.println("Found");
        }
        else{
            System.out.println("Not found");
        }

        System.out.println();
        delete(root, 4 );
        delete(root, 10);
        delete(root, 5);
        inOrder(root);

        System.out.println();
        printInRange(root, 06, 10);
    }
}
