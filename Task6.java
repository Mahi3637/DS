// Complete the subtractSummation method
//ASSIGNMENT TASK MUST SUBMIT
public class Task6 {

    //===================================TASK#5===================================
    // This method takes only 1 parameter which is root of the given tree
    // This method returns an Integer
    // At times you may need to typeCast root.elem to Integer
    // You can use extra helper private static methods with extra extra params as per need
    public static Integer subtractSummation( BTNode root ){
        //TO DO
         if(root == null){
            return 0;
        }

        int sum1 = sum(root.left);
        int sum2 = sum(root.right);
        return sum1 - sum2;
    }

    private static int sum(BTNode root) {
        if (root == null) {
            return 0;
        }
        return (Integer) root.elem + sum(root.left) + sum(root.right);
    }
    //============================================================================

        //return null; //remove this line once ready
    }
    //============================================================================

