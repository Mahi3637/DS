//Assignment Task (must Submit)
// Complete the rangeSum method
public class Lab4P2Task4 {

    //===================================TASK#4======================
    // This method takes only three parameters
    // first one is the root of the given tree
    // second one the low range and third one is high range
    // You can use extra helper private static methods as per need
    public static Integer rangeSum( BSTNode root, Integer low, Integer high ){
        //TO DO

        if(root == null){
            return 0;
        }
        int sum = 0;
        
        if(root.elem < low){
            return rangeSum(root.right, low, high);
        }
        if(root.elem > high){
           return rangeSum(root.left, low, high);
        }
        return root.elem + rangeSum(root.right, low, high) +  rangeSum(root.left, low, high); // remove this line
    }
    //===============================================================


}
