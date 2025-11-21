package h1;

import java.util.Arrays;
import java.util.Scanner;
public class H1_main {
    public static  void main(String[] args){
        int [] myArray = {5,6,7,10};
        int hilfe;
        for (int i=0;i<myArray.length /2;i++){
            hilfe = myArray[myArray.length - i-1];
            myArray[myArray.length - i-1] = myArray[i];
            myArray[i] = hilfe;
        }
        System.out.println(Arrays.toString(myArray));


    }
}
