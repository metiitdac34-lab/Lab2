import java.util.Scanner;
import patients.InHousePatient;
import patients.Patient;

public class Program {
    
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the Patient id:");
    int pId=sc.nextInt();
    System.out.println("Enter the Patient Name:");
    String pName=sc.next();
    System.out.println("Enter the Patient Bedtype:");
    int bedType=sc.nextInt();
    System.out.println("Enter the Patient Admitted Days:");
    int noOfDays=sc.nextInt();  

    Patient jack=new Patient(pId, pName, bedType, noOfDays);
    System.out.println("Your bill is :"+jack.getBillAmount());

    Patient jill=new InHousePatient(pId,pName,bedType,noOfDays,5);
    System.out.println("Your bill is :"+jill.getBillAmount());
   
  
}



}
