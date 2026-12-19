    
public class Lab4P2Task5 {

    //===================================TASK#5======================
    // This method takes only one parameter
    // it is root of the given tree
    // You can use extra helper private static methods as per need
    public static Integer mirrorSum( BSTNode root ){
        //TO DO
        if(root == null){
            return 0;
        }

        return mirrorHelper(root.left , root.right);
    }

    private static Integer mirrorHelper(BSTNode left, BSTNode right){
        if(left == null || right == null){
            return 0;
        }
        int currSum = left.elem + right.elem;
        int innSum = mirrorHelper(left.left, right.right);
        int OutSum = mirrorHelper(left.right, right.left);
        return currSum+innSum+OutSum;
    }
    //===============================================================


}
