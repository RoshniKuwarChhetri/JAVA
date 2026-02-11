class Activity
{
public static void main(String[]args)
{
//print the sum of 2 integer number
int e1=2;
int e2=3;
int sum1=e1+e2;
System.out.println(sum1);//5

//print sum of 2 floating point number

float f1=1.6f;
float f2=1.4f;
float sum2=f1+f2;
System.out.println(sum2);

//print sum of 1 integer and 1 floating point number

float sum3 = ((float)e1+f1);
System.out.println(sum3);

//print sum of 2 integer numbers which is stored in byte
byte sum4 = (byte)(e1+e2);
System.out.println(sum4);

//print sum of 2 integer numbers which are stored in short 
short sum5 = (short)(e1+e2);
System.out.println(sum5);


}
}