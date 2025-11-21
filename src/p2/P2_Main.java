package p2;
import java.util.Arrays;

public class P2_Main {
    public static void main(String[] args) {
        int [] numbers = {8,2,3,8};
        int max;
        int minIndex;
        max = numbers[0];
        minIndex = 0;
        for (int i=0;i<numbers.length;i++){
            if(numbers[i]>max){
                max = numbers[i];
                minIndex = i;
            }
        }
           System.out.println("Array: " + Arrays.toString(numbers));
           System.out.println("Max: " + max);
           System.out.println("Min: " + minIndex);
    }
}
