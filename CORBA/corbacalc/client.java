package corbacalc;
import org.omg.CORBA.*;
import java.util.*;
import org.omg.CosNaming.*;
public class client {
public static void main(String[] args) throws Exception
{
	ORB orb=ORB.init(args,null);
	NamingContextExt nc =NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService"));
     calculator obj = calculatorHelper.narrow(nc.resolve_str("calci"));
     Scanner sc=new Scanner(System.in);

	   while(true)
	   {
	   System.out.println("1. Add");
	   System.out.println("1. subtract");
	   System.out.println("1. mul");
	   System.out.println("1. divide");
	   System.out.println("1. exit");
	   System.out.println("Enter option");
	   int option=sc.nextInt();
	   if(option==5.0)
		   break;
	   
	   System.out.println("Enter num1");
	   double a=sc.nextDouble();
	   System.out.println("Enter num1");
	   double b=sc.nextDouble();
	  double res= obj.calculatorfunc(a,b,option);
	  System.out.println(res);
	   }
}
}