import java.util.*;
import java.lang.*;
import java.io.*;

public class HW4 {

  public static void main (String[] args) throws java.lang.Exception
  {
    Scanner input = new Scanner (System.in);
    int n = input.nextInt();
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
    int sum = 0;
      for(int i=0;i<n;i++){
      sum = sum + arr[i];
    }
    double avg = sum / n;

    System.out.println("The average number : "+avg);

  }
}   

