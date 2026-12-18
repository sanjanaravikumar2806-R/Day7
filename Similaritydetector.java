import java.util.Scanner;
public class Similaritydetector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sentence 1: ");
        String s1 = sc.nextLine().toLowerCase().replace(" ", "");
        System.out.print("Sentence 2: ");
        String s2 = sc.nextLine().toLowerCase().replace(" ", "");
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagrams");
        } else {
            int count = 0;
            for (int i = 0; i < s1.length(); i++) {
                if (s2.contains(String.valueOf(s1.charAt(i)))) {
                    count++;
                }
            } if (count == s1.length()) {
                System.out.println("Both sentences are Anagrams");
            } else {
                System.out.println("Not Anagrams");
            }
        }
    }                                                      
}
