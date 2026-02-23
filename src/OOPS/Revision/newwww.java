package OOPS.Revision;

public class newwww {
    public static void main(String[] args)
    {
        student st1=new student();
        st1.age=25;
        st1.real=true;
        st1.name="this is fucked";
        //s1.printt();
    }
    static class student
    {
        String name=this.name;
        int age=this.age;
        Boolean real=this.real;
         void printt()
        {
        System.out.println(this.age);
        System.out.println(this.name);
        System.out.println(this.real);
    }
    }          
}

