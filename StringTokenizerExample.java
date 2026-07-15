import java.util.StringTokenizer;

public class StringTokenizerExample {
    public static void main(String[] args) {
        String str = "Hello,welcome,to,Java,Programming";
        StringTokenizer st = new StringTokenizer(str, ",");
        System.out.println("Tokens in the string:");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }

}
