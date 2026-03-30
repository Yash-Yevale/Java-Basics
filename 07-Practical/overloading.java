class Sum{
 int sum(int a, int b){
 return a+b;} 
 int sum(int a, int b, int c){
 return a+b+c;}
 double sum(double a, double b, double c){
 return a+b+c;}
}

class overloading
{
 public static void main(String args[])
{
 Sum obj = new Sum();
 System.out.println("Result 1 :"+obj.sum(10,20));
 System.out.println("Result 2 :"+obj.sum(10,20,30));
 System.out.println("Result 3 :"+obj.sum(10.25,20.25,30.50));
}
}