class BookTheatreSeat
{
    int total_seats=10;
    synchronized void bookseat(int seats)
    {
        if(total_seats>=10)
        {
            System.out.println("seats booked successfully");
            total_seats=total_seats-seats;
            System.out.println("seats left:" +total_seats);
        }
        else
        {
            System.out.println("sorry your seat does not booked");
            System.out.println("seats left:" +total_seats);
        }
    }

}
class MovieBookApp extends Thread
{
    static BookTheatreSeat b;
    int seats;
    public void run()
    {
        b.bookseat(seats);
    }
    public static void main(String[]args)
    {
        b=new BookTheatreSeat();
        MovieBookApp deepak=new MovieBookApp();
        deepak.seats=7;
        deepak.start();
        MovieBookApp amit=new MovieBookApp();
        amit.seats=5;
        amit.start();
    }
}