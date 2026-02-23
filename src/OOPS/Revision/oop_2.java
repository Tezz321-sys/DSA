package OOPS.Revision;

public class oop_2 {
    public static void main(String[] args) {
        //in this it will cover
        //oop_2_Packages_static_singleton class_in-builts_methods
    test one=new test(24,"test subject",true);
    one.prnt();
    }
    static class test{
        int age;
        String name;
        Boolean Isworking;

        test(int age,String name,Boolean Isworking)
        {
            this.name=name;
            this.age=age;
            this.Isworking=Isworking;
        }
         void prnt() {
            System.out.println(this.age);
            System.out.println(this.name);
            System.out.println(this.Isworking);
        }
    }
}
