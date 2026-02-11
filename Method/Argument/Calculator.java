class Calculator
{
public static void add(int a, int b)
{
 int add=a+b;
 System.out.println(add);
}
public static void subtract(int x,int y)
{
 int subtract = x-y;
 System.out.println(subtract);
} 

public static void divide(int c, int d)
{
 float divide=c/d;
 System.out.println((float)divide);
}
public static void multiply(int e, int f)
{
int multiply=e*f;
 System.out.print(multiply);
}
public static void main (String[]args)
{
 add(2,3);
 subtract(2,3);
 divide(2,3);
 multiply(2,3);


}
}