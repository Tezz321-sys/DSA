import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("hello world");
        Scanner input=new Scanner(System.in);
        System.out.println("Enter age: ");
        int age=input.nextInt();
        if(age>=18 && age<=65)
        {
            System.out.println("adult");
        }
        else if (age>=65) {
            System.out.println("Senior citizen ");
        }
        else{
            System.out.println("not enough ur a baby");
        }
    }
        }


