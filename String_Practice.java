import java.io.*;
import java.util.*;
class String_Practice {
    public static void main(String[] args){
  Stack();   
    }
  static void Stack(){
    String S = "hello";
   Stack <Character> stack  = new Stack<Character>();
   for(int i = 0; i<S.length(); i++){
    System.out.println(stack.push(S.charAt(i)));
   }
  System.out.println(stack.pop());
  for (int i= 0;i<S.length();i++){
    Stack <Character> newstack  = new Stack<Character>();
    newstack = stack.pop();

  }
  System.out.println(newstack);

 

        }

}
