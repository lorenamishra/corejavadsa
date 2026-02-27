class Student
{
    String name;
    int roll;
    double mark;
}
class oop3{
    public static void main(String[]args){
        Student s=new Student();
        s.name="muna";
        s.roll=1;
        s.mark=90.50;
        System.out.println("name="+s.name);
        System.out.println("roll="+s.roll);
        System.out.println("mark="+s.mark);
    }
}