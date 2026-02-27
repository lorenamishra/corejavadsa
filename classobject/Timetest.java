class Time{
	int h,m,s;
}
class Timetest{
	public static void main(String[]args){
    Time t1=new Time();
    t1.h=5;
    t1.m=45;
    t1.s=55;
    Time t2=new Time();
    t2.h=4;
    t2.m=20;
    t2.s=15;
    Time t3=new Time();
    t3.s=t1.s+t2.s;
    t3.m=t1.m+t2.m+t3.s/60;
    t3.s=t3.s%60;
    t3.h=t1.h+t2.h+t3.m/60;
    t3.m=t3.m%60;
    System.out.println(t1.h+"  "+t1.m+"  "+t1.s);
    System.out.println(t2.h+"  "+t2.m+"  "+t2.s);
    System.out.println(t3.h+"  "+t3.m+"  "+t3.s);
	}
}