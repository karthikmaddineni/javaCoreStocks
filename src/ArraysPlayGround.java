import java.util.Arrays;

public class ArraysPlayGround {
    public static void main(String[] args){
        int[] intArray = new int[]{1,2,3,4,5,6,7,8,9,10};//declaring and initilizing with content
        //type  Arrayname   new  inttype {content}
        int[] intArray2 = new int[5];//declaring an arry with size 5
        //index starts with 0
        //
        System.out.println(intArray[9]);
        System.out.println(intArray.length);
        //for loops
        int[] sqArray = new int[10];
        for(int i=0;i<intArray.length;i++){
            sqArray[i]=intArray[i]*intArray[i];
        }
        //int[] arrayName = new int[]{1,2,3,4};
        //String[] arrayName = new String[]{'kar','th','ik'};
        //int[] arrayNAme=new int[5];
        //here to print the array, we use the toString() method to override it, or else we get the
        //to print an array, we need to use the "Arrays.toString(sqArray)", so arrys are built-in objects
        System.out.println(Arrays.toString(sqArray));
        //for-each
        int ii=0;
        int[] cubeArray = new int[10];
        for(int currentValue: intArray){
            cubeArray[ii]=currentValue*currentValue*currentValue;
            ii++;
        }
        System.out.println(Arrays.toString(cubeArray));

        String[] tickerSymbols = new String[]{"APPL","TSLA","MSFT","NVDA"};
        System.out.println(Arrays.toString(tickerSymbols));
        for(String currentTikcer : tickerSymbols){
            System.out.println(currentTikcer);
            //System.out.print(currentTikcer);
        }
    }
}
