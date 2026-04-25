import java.util.*;
import java.lang.*;
import java.io.*;
public class HW3 {
   
  public static void main (String[] args) throws java.lang.Exception
  {
    Scanner input = new Scanner (System.in);
    int n = input.nextInt();
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
    int small = arr[0];
      for(int i=0;i<n;i++){
      if(small > arr[i]){
        small = arr[i];
      }
    }

    System.out.println("The smallest number : "+small);

  }
}
