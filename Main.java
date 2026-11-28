import java.util.Scanner;
public class Main
{
    static Scanner input = new Scanner(System.in);
    static double x = 0;

    public static void displaySeats(char[][] seats)
    {
        for(int i = 0; i < seats.length; i++)
        {
            for(int j = 0; j < seats[i].length; j++)
            {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static char[][] bookSeat(char[][] seats)
    {

        byte Seatrow = 0, Seatcol = 0;

        do
        {
            System.out.println("Enter Row Number: ");
            Seatrow = input.nextByte();

            if(Seatrow < 1 || Seatrow > seats.length)
            {
                System.out.println("Invalid Seat.");
            }

        } while(Seatrow < 1 || Seatrow > seats.length);

        do
        {
            System.out.println("Enter Column Number: ");
            Seatcol = input.nextByte();

            if(Seatcol < 1 || Seatcol > seats[0].length)
            {
                System.out.println("Invalid Seat.");
            }

        } while(Seatcol < 1 || Seatcol > seats[0].length);

        Seatrow--;
        Seatcol--;

        if(seats[Seatrow][Seatcol] == 'X')
        {
            System.out.println("Seat already booked.");
        }
        else
        {
            seats[Seatrow][Seatcol] = 'X';
            x++;
        }

        return seats;
    }

    public static char[][] cancelBooking(char[][] seats)
    {

        byte Seatrow = 0, Seatcol = 0;

        do
        {
            System.out.println("Enter Row Number: ");
            Seatrow = input.nextByte();

            if(Seatrow < 1 || Seatrow > seats.length)
            {
                System.out.println("Invalid Seat.");
            }

        } while(Seatrow < 1 || Seatrow > seats.length);

        do
        {
            System.out.println("Enter Column Number: ");
            Seatcol = input.nextByte();

            if(Seatcol < 1 || Seatcol > seats[0].length)
            {
                System.out.println("Invalid Seat.");
            }

        } while(Seatcol < 1 || Seatcol > seats[0].length);

        Seatrow--;
        Seatcol--;

        if(seats[Seatrow][Seatcol] == 'O')
        {
            System.out.println("Seat is already available.");
        }
        else
        {
            seats[Seatrow][Seatcol] = 'O';
            x--;
        }

        return seats;
    }

    public static void showAllMovies(String[] movieNames)
    {
        for(int i = 0; i < movieNames.length; i++)
        {
            System.out.println((i + 1) + " " +movieNames[i]);
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
        byte Seatrow = 0, Seatcol = 0;
        System.out.println("Enter number of rows: ");
        Seatrow = input.nextByte();
        System.out.println("Enter number of columns: ");
        Seatcol = input.nextByte();

        char[][] Seats = new char[Seatrow][Seatcol];

        System.out.println("Enter number of movies: ");
        byte Movie = input.nextByte();

        String[] movieNames = new String[Movie];

        input.nextLine();

        for(int i = 0; i < Movie; i++)
        {
            System.out.println("Enter movie " + (i + 1) + ": ");
            movieNames[i] = input.nextLine();
        }

        for(int i = 0; i < Seatrow; i++)
        {
            for(int j = 0; j < Seatcol; j++)
            {
                Seats[i][j] = 'O';
            }
        }

        loop: while(true)
        {
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seats");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show All Movies");
            System.out.println("5. Show number of available and booked seats");
            System.out.println("0. Exit");

            byte choice = input.nextByte();

            switch(choice)
            {
                case 1:
                    displaySeats(Seats);
                    break;
                case 2:
                    bookSeat(Seats);
                    double totalSeats = x / (Seatrow * Seatcol) * 100;
                    if(totalSeats >= 80)
                    {
                        System.out.println("Almost Full.");
                    }
                    break;
                case 3:
                    cancelBooking(Seats);
                    break;
                case 4:
                    showAllMovies(movieNames);
                    break;
                case 5:
                    System.out.println("number of available: " + ((Seatrow * Seatcol) - x));
                    System.out.println("booked seats: " + (x));
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break loop;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}