import java.util.Scanner;
public class ClassWork {
    public static void main(String_Practice[] args){
     Scanner sc=new Scanner(System.in);
   
     int arr[]=new int[20];
     arr[0]=3;
     arr[1]=7;
     arr[2]=9;
     arr[3]=11;
     arr[4]=0;
   
        System.out.println("Enter the numbers from index 0 to 5");
        for(int i=0;i<=arr.length;i++){ 
        System.out.println(" Enter the value to insert:");
        arr[i]=sc.nextInt();
        }
    }
}
