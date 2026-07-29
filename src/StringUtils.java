public class StringUtils {
    public static void main (String[] args){
        System.out.println(reverse("Haneen"));
        System.out.println(isPalindrome("level"));
        System.out.println(countWords("Ballout"));
    }
    public static String reverse (String name ){
    String reversed ="";
    for (int i=name.length()-1 ; i >= 0 ; i -- )
        reversed += name.charAt(i);
    return  reversed;
    }
    public static boolean isPalindrome(String text){
       String word=text;
    return text.equals(word);
    }
    public static int countWords(String word){
        return word.length();
    }
}
