import java.util.*;
public class FlightBookingApp {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Admin admin=new Admin("Thiru");

        ArrayList<passenger> passengers =new ArrayList <>();
        ArrayList<Flight> flights = new ArrayList <>();
        ArrayList<Booking> bookings = new ArrayList <>();

        flights.add(new Flight("AI101","Chennai","Delhi",3500));
        flights.add(new Flight("EK505","Mumbai","Dubai",8500));
        flights.add(new Flight("ING202","Pune","KolKata",4500));

       int passengerIdCounter=1;

       while (true){ 
           admin.showMenu();
           System.out.println("Enter your choice:");
           int choice=sc.nextInt();
           sc.nextLine();

           switch (choice)
           {
            case 1:
                System.out.println("Enter passenger Name");
                String pname=sc.nextLine();
                System.out.println("Enter Contact");
                String contact=sc.nextLine();

                passengers.add(new passenger(passengerIdCounter++,pname,contact));
                System.out.println("Passenger Registerd!");
                 break;

            case 2:
                System.out.println("Available Flight");
                for(Flight f:flights)
                {
                    System.out.println(f.getFlightNo()
                          +": "+f.getSource()
                          +"-> "+f.getDestination()
                          +": Rs."+f.getPrice());
                }

                 break;

            case 3:
                 if(passengers.isEmpty()){
                    System.out.println("Register a passenger First...");

                    break;
                 }

                 System.out.println("Passengers List:");
                 for(passenger p : passengers)
                 {
                 System.out.println(p.getId()+": "+
                 p.getName());
                 } 
                  
                 System.out.println("Enter passenger ID:");
                 int pid =sc.nextInt();
                 sc.nextLine();

                 passenger selectedpssenger =null;
                 for(passenger p:passengers)
                 {
                    if(p.getId()==pid)
                    {
                        selectedpssenger=p;
                        break;
                    }
                 }
                 if(selectedpssenger==null)
                 {
                    System.out.println("Invalid ID");
                    break;
                 }
                 System.out.println("Flights");
                 for(int i=0;i<flights.size();i++)
                 {
                     System.out.println((i+1)+". "+flights.get(i).getFlightNo());
                 }
                  
                 System.out.println("Choose Flight Number:");
                 int fid=sc.nextInt();
                 sc.nextLine();

                System.out.println("Enter Travel Date (dd-mm-yyyy): ");
                String date=sc.nextLine();

                bookings.add(new Booking(selectedpssenger, flights.get(fid-1), date));
                System.out.println("Flight Booked");
                  break; 

            case 4:
                 if(bookings.isEmpty()){
                    System.out.println("No Booking yet");
                    break;
                 }

                 for(Booking b: bookings){
                    b.dispaly();
                 }

                 break;

            case 5:
                System.out.println("Enter Source");
                String src=sc.nextLine().toLowerCase();
                System.out.println("Enter Destination");
                String dest=sc.nextLine().toLowerCase();

                boolean found =false;
                System.out.println("Search Result:");
                for(Flight f:flights)
                {
                  if(f.getSource().toLowerCase().equals(src) && f.getDestination().toLowerCase().equals(dest))
                  {
                    System.out.println(f.getFlightNo()+": "+
                    f.getSource()+"-> "+
                    f.getDestination()+" - "+
                    f.getPrice());
                    found=true;
                  }
                }
                if(!found){
                    System.out.println("No flights found for the selected route");
                }
                 break;
            case 6:
                System.out.println("Exiting...");
                sc.close();
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice");
           }

       }

    }
}
