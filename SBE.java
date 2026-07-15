public class SBE {
    public static void main(String[] args){

        StringBuffer sb = new StringBuffer("Hello");

        sb.append("World");
        System.out.println("StringBuffer after append: " + sb);
        sb.insert(6,"Java");
        System.out.println("StringBuffer after insert: " + sb);
        sb.replace(6,10,"Programming");
        System.out.println("StringBuffer after replace: " + sb);
        sb.delete(2,5);
        System.out.println("StringBuffer after delete: " + sb);
        sb.reverse();
        System.out.println("StringBuffer after reverse: " + sb);
    }
}
