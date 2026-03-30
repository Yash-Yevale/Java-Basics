import java.util.Scanner;
class AccessDenied extends Exception
{
 public String toString(){
  return "Access Denied! Please enter correct code";  }
}
class check{
  String code = "Yash@9172";
  void validate(String password) throws AccessDenied{ 
  if(!password.equals(code))
  {
   throw new AccessDenied(); }
  System.out.print("\nMatch Found Sucessfully!");    }  
}
class securitycode {
	 public static void main(String args[]){
  Scanner sc = new Scanner(System.in);
  System.out.print("\nEnter The Security Code :");
  String password = sc.nextLine();
  check obj = new check();
  try{
   obj.validate(password);    }
   catch(AccessDenied e){
    System.out.print("\n"+e); }  }
}