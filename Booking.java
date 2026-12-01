public class Booking {
    private passenger passenger ;
    private Flight flight;
    private String date;

    
    public Booking(passenger passenger,Flight flight, String date){
        this.passenger=passenger;
        this.flight=flight;
        this.date=date;
    }
    public void dispaly(){
        System.out.println("passenger: "+passenger.getName()+"("+passenger.getContact()+")");
        System.out.println("Flight: "+flight.getFlightNo()+"-"+flight.getSource()+" to "+flight.getDestination());
        System.out.println("Date: "+date+ " Rs."+flight.getPrice());
        System.out.println("----------------------------");
    }
}
