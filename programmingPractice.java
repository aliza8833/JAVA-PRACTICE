public class programmingPractice{
   public static void main (String_Practice[] args ){
primeNumber(9);
leapYear(2014);
   }
   static void primeNumber(int num){
int count = 0;
for (int i=1;i<num;i++){
if (num % i == 0 ){
   count++;;
}
}
if(count ==2){
   System.out.println("prime no");
}
else{
   System.out.println("Not a prime number");
}

   }
   static void leapYear(int year){
   
      if(year % 4 == 0){
         if(year%100 == 0){
            if(year%400== 0){
               System.out.println("Leap year");
            }
         }
         System.out.println("Leap year"); 
      }
   }
   

}