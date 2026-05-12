package test;

public abstract class Vehical {

	 private String OwnerName;
	 private int  VehicleNumber;
	 private  String VehicleType;
	  
	 public abstract void displayProfile();
	 
	 
	 
	 public String getOwner() {
		 return OwnerName;
	 }
	 public void setOwner(String owner) {
		 Owner = owner;
	 }
	 public int getVehicleNumber() {
		 return VehicleNumber;
	 }
	 public void setVehicleNumber(int vehicleNumber) {
		 VehicleNumber = vehicleNumber;
	 }
	 public String getVehicleType() {
		 return VehicleType;
	 }
	 public void setVehicleType(String vehicleType) {
		 VehicleType = vehicleType;
	 }
	 
	 
}
