import java.util.Scanner;

public class VowelCounter {
    public static int countVowels(String text){
        int vowelCount = 0;
        String lowerText =text.toLowerCase();
        for(int i = 0; i < lowerText.length(); i++){
            char c = lowerText.charAt(i);
            if(c == 'a' || c == 'e' || c == 'o' || c == 'ö' || c == 'u' || c == 'ü' || c == 'ı' || c == 'i'){
                vowelCount++;
            }
        }
        return vowelCount;
    }
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = scanner.nextLine();
        int a = countVowels(sentence);
        System.out.println("Your sentence contains " + a + " vowels.");

    }
    }
