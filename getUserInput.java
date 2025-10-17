

public class getUserInput {
    public static void main(String_Practice[] args){
float f1 = 34f;
float f2 = 34f;
float f = f1 * f2;
System.out.println(f);
checkAge(13);
checkAge(15);
checkAge(80);
System.out.println(valueReturn(4, 5));
for(int i = 1;i<5;i++){
    System.out.println("the value of "+ i + "is " + doubleValue(i));
}
swapNumbers(2, 3);

String_Practice x1 = "110";
String_Practice x2 = "011";
binaryToInt(x1,x2);
evenOdd(45);
 
    }
static void checkAge(int age){
    if (age>14 && age<20){
        System.out.println("Your are teen");
    }
    else if(age>20){
System.out.println("you are old");
    }
    else{
        System.out.println("you are child");
    }

   }
   static int valueReturn(int x , int y){
    return  x+y;
   } 
   static int doubleValue(int x){
  return  x*2;
   }
   static void swapNumbers(int num1, int num2){
    int temp = num1;
    num1 = num2;
    num2 = temp;
System.out.println("value of num1 is" + num1 + "and num2 is" + num2);
   }
 static void binaryToInt(String_Practice x1,String_Practice x2){
int num1 = Integer.parseInt(x1,2);
int num2 = Integer.parseInt(x2,2);
int sum = num1 + num2;
String_Practice result = Integer.toBinaryString(sum);
System.out.println("sum of the binary is" + result);
 }
static void evenOdd(int num){
   
    if (num % 2 == 0 ){
       System.out.println("even");
    }
    else{
        System.out.println("odd");
    }
 }


 }   

