// import java util en
import java.util.*;

public class fillArray {
    public static void main(String[] args) {
        Scanner scnr = new Scanner (System.in);
        //define random variable rand
        Random rand = new Random();
      //  int [] arr = new int[10];
        int [] arr;
        //command line promopt
        System.out.println("Enter a new size for the array: ");
        //prompt user for new size
        int newSize = scnr.nextInt();
        // set the size of array to user input
        arr = new int[newSize];
        // fill array with randoms numbers to the length of the user selcted size array
        for (int i = 0; i < arr.length; i++) {
            //fill array with random numbers between 10 and 60
            arr[i] = rand.nextInt(10,60);
            System.out.println(arr[i]);

        
        }
        
    }
    
}
