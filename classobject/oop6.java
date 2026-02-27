class Student
{

    private String name;
    private int roll;
    private double mark;
    void init(){
        name="muna";
        roll=1;
        mark=90.50;
    }
    void disp(){
        System.out.println("name="+name);
         System.out.println("roll="+roll);
         System.out.println("mark="+mark);
        }
class oop6{
        public static void main(String[]args){
            Student a=new Student();
             // s.name="muna"; error
             s.init();
             s.disp();
        }
    }
