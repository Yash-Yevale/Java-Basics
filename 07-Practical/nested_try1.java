import java.util.Scanner;
class nested_try1{
public static void main(String args[])
{
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter a value :");
 int a = sc.nextInt();
 try{
 if(a == 0){
int value = 42/a;}
 try{
   if(a == 1){
int value = 42/(a-a);}
 }catch(ArrayIndexOutOfBoundsException e){
   System.out.println("\n Array is out of Bound");}
}catch(ArithmeticException e){
 System.out.println("\n Divide by zero Exception Occured!");} 
finally{
 System.out.println("\n Value of a = "+a);}}
}