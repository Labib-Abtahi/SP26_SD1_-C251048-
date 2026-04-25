import java.util.Scanner;

public class HW9 {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner input = new Scanner(System.in);

        String s = input.nextLine().toLowerCase();

        int vowel = 0;
        int consonant = 0;

        for(int i = 0 ; i < s.length() ; i++){
            char c = s.charAt(i);

            if(c >= 'a' && c <= 'z'){
                if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    vowel++;
                } else {
                    consonant++;
                }
            }
        }

        System.out.println("Vowels = " + vowel);
        System.out.println("Consonant = " + consonant);
    }
}