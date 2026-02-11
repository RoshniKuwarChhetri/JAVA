class Narrowing
{

public static void main(String[]args)

{

// double into float 
double a=30.90990009;
float b=(float)a;
System.out.println(a);//30.90990009
System.out.println(b);//30.90

// double into long 
double c=30.90990009;
long d=(long)c;
System.out.println(c);//30.90990009
System.out.println(d);//30

// double into int 
double e=30.90990009;
int f=(int)e;
System.out.println(e);//30.90990009
System.out.println(f);//30

// double into short 
double g=300000.90990009;
short h=(short)g;
System.out.println(g);//300000.90990009
System.out.println(h);

// double into byte
double i=300000.90990009;
byte j=(byte)i;
System.out.println(i);//300000.90990009
System.out.println(j);

// float into long
float k=300000.99f;
long l=(long)k;
System.out.println(k);//300000.99
System.out.println(l);

// float into int
float m=300000.99f;
int n=(int)m;
System.out.println(m);
System.out.println(n);

// float into short
float o=300000.99f;
short p=(short)o;
System.out.println(o);
System.out.println(p);

// float into byte
float q=300000.99f;
byte r=(byte)q;
System.out.println(q);
System.out.println(p);

// long into int
long s=300000;
int t=(int)s;
System.out.println(s);//300000
System.out.println(t);//300000

// long into short
long u=300000;
short v=(short)u;
System.out.println(u);//300000
System.out.println(v);

// long into byte
long w=300000;
byte x=(byte)w;
System.out.println(w);//300000
System.out.println(x);

// int into short
int y=300000;
short z=(short)y;
System.out.println(y);//300000
System.out.println(z);

// int into byte
int A=300000;
byte B=(byte)A;
System.out.println(A);//300000
System.out.println(B);

// short into byte
short C=12345;
byte D=(byte)C;
System.out.println(C);//12345
System.out.println(D);

// double into char
double E=122.0;
char F=(char)E;
System.out.println(E);//122.0
System.out.println(F);//z

// float into char
float G=122.0f;
char H=(char)G;
System.out.println(G);//122.0
System.out.println(H);//z


// long into char
long I=122;
char J=(char)I;
System.out.println(I);//122
System.out.println(J);//z


// int into char
int K=122;
char L=(char)K;
System.out.println(K);//122
System.out.println(L);//z

// short into char
short M=122;
char N=(char)M;
System.out.println(M);//122
System.out.println(N);//z

// byte into char
byte O=122;
char P=(char)M;
System.out.println(O);//122
System.out.println(P);//z


}
}