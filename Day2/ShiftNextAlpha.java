import java.util.Scanner;

public class Main
{
    static String reverseString(String str) {
        String empStr = "";

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if(ch >= 'a' && ch <= 'z') {
                int val = (ch - 'a') + 1;
                int div = (val % 26) + 'a';
                empStr += (char)div;
            }
            else if(ch >= 'A' && ch <= 'Z') {
                int val = (ch - 'A') + 1;
                int div = (val % 26) + 'A';
                empStr += (char)div;
            }
        }

        return empStr;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String str = in.nextLine();

        System.out.println(Main.reverseString(str));
    }
}
