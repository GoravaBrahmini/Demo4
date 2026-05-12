package test;

import java.util.Scanner;

public class MainData {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		     
		   System.out.println("enetr Owner Name: ");
		   String OwnerName=sc.next();
		   System.out.println("enetr  Vehicle Number: ");
		   int  VehicleNumber=sc.nextInt();
		   System.out.println("enter Vehicle Type:");
		   String VehicleType=sc.next();
           
			System.out.println("Enter a cenetr name:");	
			String ServiceCenterName=sc.next();
			System.out.println("enter  a service Category: ");
			String SericeCategory=sc.next();
			
			Vehical v = (Vehical)new ServiceVehical();
			 
			 boolean option=true;
			  int result=sc.nextInt();
			 while(option) {
				 System.out.println("1. Update Service Category");
                  System.out.println("2. Update Service Center");
                  System.out.println("3. View Profile");
                  System.out.println("4. Exit");
			 }
			 switch(option);
			 case 1:
				 
				  
			 
			
		 }

	}

}
