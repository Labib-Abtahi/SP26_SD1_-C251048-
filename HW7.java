import java.util.*;
import java.lang.*;
import java.io.*;

public class HW7 {
 

  public static void main (String[] args) throws java.lang.Exception
  {
    Scanner input = new Scanner (System.in);
    int n = input.nextInt();
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
      Arrays.sort(arr);
      for(int i=0;i<n;i++){
     System.out.print(arr[i]+ " ");

      }
    }


}
   

