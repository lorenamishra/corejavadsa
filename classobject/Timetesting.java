class Time{
	private int h,m,s;
	Time(){
		h=0;
		m=0;
		s=0;
	}
	Time(int h,int m,int s){
       this.h=h;
       this.m=m;
       this.s=s;
	}
	void display(){
		System.out.println(h+":"+m+":"+s);
	}
	void add(Time t1, Time t2){
		this.s=t1.s+t2.s;
		this.m=t1.m+t2.m+this.s/60;
        this.s=this.s%60;
        this.h=t1.h+t2.h+this.m/60;
        this.m=this.m%60;
	}
}
class Timetesting{
	public static void main(String[]args){
		Time t1=new Time(5,45,55);
		Time t2=new Time(4,20,15);
		Time t3=new Time();
		t3.add(t1,t2);
		t1.display();
		t2.display();
		t3.display();
	}
}