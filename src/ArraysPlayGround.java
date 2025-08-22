import java.util.Arrays;

public class ArraysPlayGround {
    public static void main(String[] args){
        int[] intArray = new int[]{1,2,3,4,5,6,7,8,9,10};//declaring and initilizing with content
        //type  Arrayname   new  inttype {content}
        int[] intArray2 = new int[5];//declaring an arry with size 5
        //index starts with 0
        System.out.println(intArray[9]);
        System.out.println(intArray.length);
        //for loops
        int[] sqArray = new int[10];
        for(int i=0;i<intArray.length;i++){
            sqArray[i]=intArray[i]*intArray[i];
        }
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
        for(String currentTikcer : tickerSymbols){
            System.out.println(currentTikcer);
            System.out.print(currentTikcer);
        }
    }
}
