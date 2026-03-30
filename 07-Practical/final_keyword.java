class A{

  final int value = 45;
 final void message()
{
  System.out.println("\nThis is a final method");
 }
}

class final_keyword extends A
{
 public static void main(String args[])
 {
  A obj = new A(); 
  obj.message();
  System.out.print("The value is = "+obj.value);
 } 
}
