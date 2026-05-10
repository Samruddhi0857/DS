package corbacalc;

public class calcimpl extends calculatorPOA {
   public double calculatorfunc(double a,double b,int option)
   {
	   switch(option)
	   {
	   case 1:
		  return a+b;
		   
	   case 2:
		   return a-b;
		  
	   case 3:
		   return a*b;
		 
	   case 4:
		   return a/b;
		  
	   default:
		   System.out.println("wrong choice");
		   return 0;
		 
	     }
	   
   }
}