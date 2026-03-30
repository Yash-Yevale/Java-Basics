import java.lang.Exception;
class demo {
static void expgenerator() throws ArithmeticException
{ 
 System.out.println("Inside Exp generator");
 throw new ArithmeticException();}
}

class throws_keyword
{
 public static void main(String args[])
{
 try{
 demo.expgenerator();
}
catch(ArithmeticException e)
{
 System.out.println("Divide by zero Exception Occurred!");}
}
}