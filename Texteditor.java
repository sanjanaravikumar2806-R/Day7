
import java.util.Scanner;
public class Texteditor{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();
        s = s.trim();
        int pos = s.lastIndexOf(" ");
        if (pos != -1) {
            s = s.substring(0, pos);
        }
        System.out.println("After removing last word:");
        System.out.println(s);
        sc.close();
    }
}
