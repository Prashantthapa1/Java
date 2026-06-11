import java.util.Scanner;

public class CountChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a word or sentence:");
        String st = sc.nextLine().trim();

        findNoOfChar(st);

        sc.close();
    }

    public static void findNoOfChar(String word) {
        int[] charCount = new int[256]; 

        for (int i = 0; i < word.length(); i++) {
            charCount[word.charAt(i)]++;
        }

        for (int i = 0; i < 256; i++) {
            if (charCount[i] > 0) {
                System.out.println("Count of '" + (char) i + "' is " + charCount[i] + ".");
            }
        }
    }
}
