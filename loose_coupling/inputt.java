package loose_coupling;
import java.util.Scanner;

class inputt{
 public String iin(){
     Scanner sc = new Scanner(System.in);
    System.out.println("enter your engine starting  type (diesel/petrol)");
    String type = sc.nextLine();
    sc.close();
     return type;
 }
}
