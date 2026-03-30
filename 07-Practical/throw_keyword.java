import java.lang.Exception;
class demo
{
static void expgenerator()
{
 try{
 int a = 42/0;}
catch(ArithmeticException e)
{
 System.out.println("In Class Demo");
 throw e;}}
}
class throw_keyword
{
 public static void main(String args[])
{
try{
 demo.expgenerator();}
catch(ArithmeticException e)
{
 System.out.println("Divide by zero Exception Occurred!");}}
}