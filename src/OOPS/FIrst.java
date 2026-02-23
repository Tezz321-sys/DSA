package OOPS;

//class=  blueprint of the whole plan/named grp of property and function
//a named group of properties and


public class FIrst {
    public static void main(String[] args)
    {

        Student student1=new Student(18,"pravin",87.87f);
        Student student2=new Student(47,"pravinsingh",87.87f);

        System.out.println(student1.roll);
        System.out.println(student1.marks);
        System.out.println(student1.name);

        System.out.println();

        System.out.println(student2.roll);
        System.out.println(student2.marks);
        System.out.println(student2.name);
        student1.show();
        System.out.println();//data of 5 student roll no,names,marks
        Student random=new Student(student1);
        System.out.println(random.name);
        Student Default=new Student();
        System.out.println(Default.name);

        Student one =new Student(18,"one ",13.56f);
        System.out.println(one.name);
        Student two=one;
        System.out.println(two.name);

        int a=15;
        int b=78;
        a=a+b;
        b=a-b;
        a=(b-a);
        System.out.println(a);
        System.out.println(b);

        Student std;
        for(int i=0;i<100000;i++)
        {
            std=new Student(18,"Name",56.3f);
        }

    }
    //important
    //class is like a rule
    //like an blueprint
    //logical construct

    //objects are physical reality
    //But objects are instace of class
    //objects are data
    //instance variable are one which are created inside class


    static class Student
    {
        int roll;
        String name;
        float marks;

//     Student(int roll,String name,float marks){
//        this.roll=roll;
//        this.name=name;
//        this.marks=marks;
//    }
        void show(){
            System.out.println("this is test " +this.name);
        }
        Student(Student other)
        {
            this.name=other.name;
            this.roll=other.roll;
            this.marks=other.marks;
        }
        Student(){
            //calling a constructor inside a constructor
            this(47,"Default pirson",178.89f);
        }

        Student(int rollno,String naame,float markss)
        {
            roll=rollno;
            name=naame;
            marks=markss;
        }

        @Override
        protected void finalize() throws Throwable {
            System.out.println("object is destroyed");
        }



    }


}
