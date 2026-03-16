import java.util.Scanner;
class FlightBooking {
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
String allNames = "";
int TotalPrize = 0;
String gender = "";
String selectedFacilites = "";
int passengers = 0;
int choice = 0;
 int adults = 0;
 int travellers = 0;
 int opt = 0;
 int finalAmount = 0;
int childrens = 0;
int infants = 0;
 System.out.println("Select your place:");
 String place = sc.nextLine();
System.out.println("enter your date(DD/MM/YYYY:");
  String date = sc.next();
  System.out.println("select passengers count:");
  passengers = sc.nextInt();
   System.out.println("Enter no of Adults(Age 12+):");
   adults = sc.nextInt();
   System.out.println("Enter no of Childrens(Age 2-12):");
   childrens= sc.nextInt();
   System.out.println("Enter no of Infants(Below 2 years):");
   infants = sc.nextInt();
  travellers = adults+childrens+infants;
for(int i=1;i<=adults;i++){
    System.out.println("Enter Adult"+i+"Name:");
    allNames +=sc.next()+"(Adult)";
}
for(int i=1;i<=childrens;i++){
    System.out.println("Enter Child"+i+"Name:");
    allNames +=sc.next()+"(Child)";
}
System.out.println("select your  classes:");
System.out.println("1.Economy(2500)2.Premiumeconomy(3500) 3.Businesseconomy(6000)");
  opt = sc.nextInt();
switch (opt){
case 1:{System.out.println("Economy:");
TotalPrize = 2500;
    break;
}
case 2:{System.out.println("premium economy:");
 TotalPrize = 3500;
    break;
}
case 3:{System.out.println("business economy");
TotalPrize = 6000;
    break;
}
default:
         {
System.out.println("invalid option");
        }
}
System.out.println("select timing:");
String time = sc.next();
System.out.println("enter person details:");
System.out.println("enter Lead Passenger Name:"); 
String leadName = sc.next();
System.out.println("Select your gender:"); 
gender = sc.next();
System.out.println("Enter Email:");
String mail = sc.next();
System.out.println("");
System.out.println("Enter Contact No:");
long contact = sc.nextLong();
finalAmount = (TotalPrize * travellers);
do{
 System.out.println("choose your facilities(one by one):");
System.out.println("1.Extrabaggage(3000) 2.Meal(2000) 3.Travelinsurance(1000) 4. None");
choice = sc.nextInt();
switch (choice){
case 1:{System.out.println("Extrabaggage added for all passengers:");
    finalAmount += (3000 * travellers);
    break;
}
case 2:{System.out.println("Meal added for all passengers:");
 finalAmount += (2000 * travellers);
    break;
}
case 3:{System.out.println("Travelinsurance added for all passengers");
finalAmount += (1000 * travellers);
    break;
}
case 4:{System.out.println("None added for all passengers:");
break;
}
default:
        {
    System.out.println("invalid option");
        }
}
}while(choice !=4);
System.out.println(" ");
System.out.println("flight booking ticket:");
System.out.println("Passengers:" +passengers);
System.out.println("LeadName:" +leadName);
System.out.println("Gender:" +gender);
System.out.println("Passengers:" +allNames);
System.out.println("Date & Time :" + date +" "+ (time));
System.out.println("Destination:" +place);
System.out.println("Email:" +mail);
System.out.println("Contact:" +contact);
System.out.println("Totalprize:"+finalAmount);
System.out.println("    ");
System.out.println("THANK YOU HAPPY JOURNEY");
sc.close();
 }
}
