import java.Util.Scanner;
public class binary c {
public static string calculation (int number) {

String S =" " ;
int modnum;

if (num==0) {
    System.out.println("binary = 0");
}
while(num > 0){
    modnum= num % 2 ;
    S = modnum + S ;
    num = num / 2 ;
}
 return S;
}
 public static void main (string[]args){
 Scanner cr = new Scanner (System.in);
 System.out.println("enter a number");
 int num = cr.nextInt();
 binary = string calculation();
 System.out.println("string conversion :" + binary);
 }
}
    

