import java.util.*;
import java.lang.*;
import java.io.*;

public class HW5 {
 

  public static void main (String[] args) throws java.lang.Exception
  {
    Scanner input = new Scanner (System.in);
    int n = input.nextInt();
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
    int even = 0;
    int odd = 0;
      for(int i=0;i<n;i++){
      if(arr[i] % 2 == 0){
          even++;
      }
      else if(arr[i] % 2 != 0){
          odd++;
      }
    }


    System.out.println("The even number : "+even);
    System.out.println("The even number : "+odd);


  }
}  

