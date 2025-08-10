import java.io.*;
import java.util.*;
import java.lang.*;
class Check{
    public void display(){
        Stack<Integer> s = new Stack<Integer>();
        int n,m;
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Enter 1 to push, 2 to pop, 3 to Exit");
            n = sc.nextInt();
            if(n==1){
                System.out.println("ENTER");
                m = sc.nextInt();
                s.push(m);
            }
            else if(n==2){
                System.out.println(s.pop());
            }
            else{
                break;
            }
        }
    }
}
public class Stack_Demo{
    public static void main(String args[]){
        Check c = new Check();
        c.display();
    }
}