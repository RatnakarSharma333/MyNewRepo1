import java.io.*;

public class Geeks {
    public static void main(String args[]) {
        char ch = 'b';
        
        // check using if else
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'
            || ch == 'u') {
            System.out.println(ch+" is a vowel");
        }else {
            System.out.println(ch+" is a consonant");
      }
    }
}
---------V1 Version of the code------------

-------  V2 Version of the code-----------

class Geeks{

    // Class-level field
    static int v = 100;

    // Instance field
    int i = 10;
    public void display(){

        // Local variable
        int s = 20;
        System.out.println(v);
        System.out.println(i);
        System.out.println(s);
    }
}
public class Main{
    public static void main(String[] args){

        // Create an object
        Geeks g = new Geeks();
        g.display();
    }
}
----------------------------------------
