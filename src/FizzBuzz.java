public class FizzBuzz {
 public static void main (String[] args) {
     for (int i=0 ; i<=100 ; i++){
         switch ((i%3==0? 1:0)+(i%5==0? 2:0)){
             case 3 -> System.out.println("FizzBuzz");
             case 2 -> System.out.println("Buzz");
             case 1 -> System.out.println("Fizz");
             default -> System.out.println(i);
         }
     }
 }
}
