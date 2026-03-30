import java.util.Scanner;

class idnotfound extends Exception
{
 String id;
 idnotfound(String name){ 
  id = name; }
 public String toString(){
  return "ID ("+id+") not found"; }
}

class passnotmatch extends Exception{
 public String toString(){
  return "Incorrect Password for given ID!"; }
}

class check{
  String id[] = {"Yash", "Aniket", "Sanmay", "Uday"};
  int pass[] = {214071, 204022, 214088, 204024};
  int flag1 = 0, flag2 = 0;
  void validate(String name, int password) throws idnotfound, passnotmatch{
   for(int i = 0; i<4; i++){
    if(id[i].equals(name)){
     flag2 = i;
     ++flag1;
     break;	 }
}
if(flag1 == 0){	
    throw new idnotfound(name);}
    if(id[flag2].equals(name) && password != pass[flag2]){
     throw new passnotmatch();}
 System.out.print("\nMatch Found Sucessfully!");   }  
}

class id_pass {
	 public static void main(String args[]){
  Scanner sc = new Scanner(System.in);
  System.out.print("\nEnter Your ID :");
  String name = sc.nextLine();
  System.out.print("\nEnter Your Password :");
  int password = sc.nextInt();
  check obj = new check();
  try{
   obj.validate(name, password);   }
   catch(idnotfound e){
    System.out.print("\n"+e);}
   catch(passnotmatch e){
    System.out.print("\n"+e); }}
}