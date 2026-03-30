class demo{
 static int a = 0;
 static int display()
 {
  a = a+1;
  return a;}
}

class static_keyword
{
 public static void main(String args[])
 {
   int i = 0;
   while(i < 5)
   {
    System.out.print("\n"+demo.display());
    i = i+1;
   }
 }
}