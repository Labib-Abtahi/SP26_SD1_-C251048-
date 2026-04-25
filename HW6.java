import java.util.*;
import java.lang.*;
import java.io.*;

public class HW6 {
   

  public static void main (String[] args) throws java.lang.Exception
  {
    Scanner input = new Scanner (System.in);
    int n = input.nextInt();
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
    int x = input.nextInt();

      int y = 0;
      for(int i=0;i<n;i++){
      if(arr[i] == x){
             y = i;
            break;
      }
    }
    System.out.println("The element founded ");
            System.out.println("The position of the element  : "+y);


  }
}

