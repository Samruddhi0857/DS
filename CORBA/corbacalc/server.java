package corbacalc;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;
public class server {

	public static void main(String[] args)  throws Exception{
		// TODO Auto-generated method stub
ORB orb=ORB.init(args,null);
POA poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
poa.the_POAManager().activate();
calcimpl obj=new calcimpl();
org.omg.CORBA.Object ref=poa.servant_to_reference(obj);
NamingContextExt nc=NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService"));
nc.rebind(nc.to_name("calci"),calculatorHelper.narrow(ref));
System.out.println("Calulator server ready");
orb.run();

		
	}

}