class Student
{
    private String name;
    private int roll;
    private double mark;
     void init(String n,int r,double mark)
     {
      
         name=n;
         roll=r;   //by default  this.roll=r;
         this.mark=mark;
     }
     void disp()
     {
         System.out.println("my name="+name);
         System.out.println("my roll="+roll);
         System.out.println("my mark="+mark);
     }
}
class oop9
{
    public static void main(String arg[])
    {
          Student s=new Student();
        
        s.init("muna",1,90.50);
         s.disp();
           Student s1=new Student();
          s1.init("kuna",2,80.50);
          s1.disp();
          Student s2=new Student();
          s2.init("eva",3,89.01);
          s2.disp();
          Student s3=new Student();
          s3.init("rimjhim",4,85.44);
          s3.disp();
          Student s4=new Student();
          s4.init("amit",5,77.23);
          s4.disp();
    }
}