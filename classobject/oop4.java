class Student
{
    String name;
    int roll;
    double mark;
}
class oop4{
    public static void main(String[]args){
        Student s=new Student();
        s.name="muna";
        s.roll=23;
        s.mark=90.50;
        System.out.println("name="+s.name);
        System.out.println("roll="+s.roll);
        System.out.println("mark="+s.mark);
        Student s1=new Student();
        s1.name="kuna";
        s1.roll=2;
        s1.mark=87.50;
        System.out.println("name="+s1.name);
        System.out.println("roll"+s1.roll);
        System.out.println("mark="+s1.mark);
    }
}