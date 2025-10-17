public class SecondProgram {
    public static void main(String_Practice[] args){
        SumArr();
StarPattern();
//Fibonacci();
//PrimeNumber(4);
//Armstrong(153);
//Factorial(3);
//System.out.println(fact(4));

    }
static void Armstrong(int number){
int j = number;
int n = 0;
while(number!= 0){
number /= 10;
n++;
   }
 int original_number = j;
  
int sum =0;
while(j!=0){
 int r = j % 10;
 sum += Math.pow(r,n);
 
 j /= 10;

}

if (sum==original_number){
    System.out.println("armstrong");
}
else{
    System.out.println("not Armstrong");
}
}
static void PrimeNumber(int number){
    int count = 0;
    for(int i=1;i<=number;i++){
    if (number%i==0){
count++;
    }}
    if(count==2){
        System.out.println("prime no");
    }
    else{
        System.out.println("not a prime no");
    }
}
static void Factorial(int number){
    int fac = 1;
for(int i=1;i<number;i++){
fac =  number * i;
}
System.out.println(fac);
}

static int  fact(int n){
    if(n==0){
        return 1;
    }
return  (n* fact(n-1));

}
static void Fibonacci(){
int Firstno=0;
int Secondno =1;
int nextno;
int number=10;
for(int i=1;i<20;i++){
nextno = Firstno + Secondno;
Firstno=Secondno;
Secondno= nextno;
System.out.println(nextno);
}
}

static void StarPattern(){
    int j,i;
    for(i = 0;i<3;i++){

        for( j = 2*(3-i); j>=0;j--){
            System.out.print("  ");

        }
        for( j=0;j<=i;j++){
                  System.out.print("*");   
    }
      System.out.println(); 
    }

   
}
static void SumArr(){
int[] Arr = {1,2,3};
int sum = 0;
 int lar = Arr[0];
for (int i=0;i<Arr.length;i++){
  
if(Arr[i]>lar){
    lar = Arr[i] ;
}

}
 System.out.println(lar); 
}
}