class Activity3
{
public static void main(String[]args)
{
int a1=8;
int a2=7;
int a3=6;
int a4=5;
int a5=4;
int a6=3;
int a7=2;
int a8=1;
//print factorial of 8
int factorial8=(a1*a2*a3*a4*a5*a6*a7*a8);
System.out.println(factorial8);

//factorial of 7
int factorial7=(a2*a3*a4*a5*a6*a7*a8);
System.out.println(factorial7);

//factorial of 4
int factorial4=(a5*a6*a7*a8);
System.out.println(factorial4);

//simple interest
int p=800000;
int t=5;
int r=12;
float si=(float)((p*r*t)/100);
System.out.println(si);

//average
int b1=40;
int b2=30;
int b3=56;
int b4=78;
int totalno=4;
float avg=(b1+b2+b3+b4)/totalno;
System.out.println(avg);

//marks of Ashish
int science=78;
int socialscience=89;
int math=99;
int english=88;
int hindi=67;
int outof=500;
int totalmarks=(science+socialscience+math+english+hindi);
double percent=((double)totalmarks/outof)*100;
System.out.println(totalmarks);
System.out.println(percent);
 

 


}
}
