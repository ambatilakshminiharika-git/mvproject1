public class Stringpg1 {
    public static void main(String[] args) {
        String s="hello";
        System.out.println(s);
        //String s1=s.concat(str: " world ");
        String s1="world";

        System.out.println(s);
        System.out.println(s1);
        System.out.println(s1.length());
        System.out.println(s1.toUpperCase());

        char[] charArray=s1.toCharArray();
//        for(char c:charArray)
//            System.out.print(c+",");
        System.out.println(s1.charAt(0));
        System.out.println(s1.charAt(1));
    }
}
