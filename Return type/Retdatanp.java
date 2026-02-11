
class Retdatanp
{
//using string
 public static String m1()
 {
  System.out.println("Hi");
  return "hello";
 }

 public static String m3()
 {
  System.out.println("yes");
  String x="Shiv";
  return x;
 }


//using object reference
 public static Retdatanp ref1()
 {
  System.out.println("object reference1");
  Retdatanp a=new Retdatanp();
  return a;
 }

//using null
 public static String m2()
 {
  System.out.println("bye");
  return null;
 }


 
//non static methods

//using string
public String m4()
 {
  System.out.println("Ram");
  return "Sita";
 }

 public String m6()
 {
  System.out.println("Krishna");
  String y="Sati";
  return y;
 }

//using object reference
 public static Retdatanp ref2()
 {
  System.out.println("object reference2");
  Retdatanp a=new Retdatanp();
  return a;
 }

//using null
 public String m5()
 {
  System.out.println("Radha");
  return null;
 }




 public static void main(String[]args)
 {
  //accessing directly
  Retdatanp n=new Retdatanp();
  m1();
  m2();
  m3();
  ref1();
  n.m4();
  n.m5();
  n.m6();
  n.ref2();

 //using print statement
  System.out.println(m1());
  System.out.println(m2());
  System.out.println(m3());
  System.out.println(ref1());
  System.out.println(n.m4());
  System.out.println(n.m5());
  System.out.println(n.m6());
  System.out.println(n.ref2());

//using variable initi

  String a=m1();
  System.out.println(a);
  System.out.println(a);

  String b=m2();
  System.out.println(b);
  System.out.println(b);

  String c=m3();
  System.out.println(c);
  System.out.println(c);

  String d=n.m4();
  System.out.println(d);
  System.out.println(d);

  String e=n.m5();
  System.out.println(e);
  System.out.println(e);

  String f=n.m6();
  System.out.println(f);
  System.out.println(f);

  Retdatanp g=ref1();
  System.out.println(g);
  System.out.println(g);

  Retdatanp h=n.ref2();
  System.out.println(h);
  System.out.println(h);


  
  
}
}
 
