import java.util.*;
import java.lang.*;
import java.io.*;
public class HW8 {
   


  public static void main (String[] args) throws java.lang.Exception
  {
  Scanner input = new Scanner(System.in);

  String s = input.nextLine();
    int j = s.length() - 1;
    int flag = 0;
  for(int i = 0 ; i < s.length() ; i++){
    if(s.charAt(i) != s.charAt(j)){
        flag = 1;
        break;
    }
    j = j-1;
  }
  if(flag == 0){
      System.out.print("PALINDROM");
  }
  else{
       System.out.print("NOT PALINDROM");
  }

  }
} 

