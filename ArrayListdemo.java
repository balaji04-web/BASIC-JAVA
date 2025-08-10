import java.io.*;
import java.util.*;
import java.lang.*;
class Booking
{
    Scanner sc=new Scanner(System.in);
    ArrayList<Integer> number = new ArrayList<Integer>();
    int no;
    void book()
    {
      System.out.println("Enter the no : ");
      no=sc.nextInt();
        if(!number.contains(no))
        {
        number.add(no);
        }
        else
        {
            System.out.println("Already exists");
        }
    }
    void display()
    {
        System.out.println("Booked numbers : "+number);
    }
    void cancel()
    {
        System.out.println("Enter the cancel no : ");
        int no=sc.nextInt();
        if(number.contains(no))
        {
            number.remove((Integer)no);
        }
        else
        {
            System.out.println("not found!!!");
        }
    }
}
public class ArrayListdemo
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Booking b=new Booking();
         int ch=0;
        while(ch!=4)
        {
        System.out.println("Enter the choice :-\n 1.Booking\n 2.Cancel\n 3.Display\n 4.Exit");
        ch=sc.nextInt();
        switch(ch)
        {
        case 1:
            b.book();
            break;
            case 2:
        b.cancel();
                break;
            case 3:
        b.display();
                break;
            case 4:
            System.out.println("Thanks....");
            break;
            default:
            System.out.println("Enter the correct number!!!");
        }
        }
    }
}