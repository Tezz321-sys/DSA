package OOPS.Revision;

public  class first {
    public static void main(String[] args)
    {


        student s1=new student();
        s1.age=19;
        s1.name="pravin";
        System.out.println(s1.age);
        System.out.println(s1.name);
        s1.changename("pravinsingh");
        System.out.println(s1.name);
        student one=new student();
        System.out.println(one.name);
        student two=one;
        System.out.println(two.name);
        two.name="shinosuke";
        System.out.println(two.name);
        System.out.println(one.name);


    }
     static class student{
        int age;
        String name;
        void changename(String name){
            this.name=name;
        }
        student(){
            this.name="harry";
            this.age=35;
        }

    }
}
