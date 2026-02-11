class Retdata
{
//Static method
 public static byte m1()
  {
  System.out.println("Hi");
  return 1;
  }
 public static short m2()
  {
  System.out.println("Hello");
  return 3455;
  }
 public static int m3()
  {
  System.out.println("yes");
  return 9764446;
  }
  public static long m4()
  {
  System.out.println("oh");
  return 9876545667886l;
  }
 public static float m5()
  {
  System.out.println("no");
  return 2.2f;
  }
 public static double m6()
  {
  System.out.println("why");
  return 4.55d;
  }
 public static char m7()
  {
  System.out.println("sorry");
  return 'A';
  }
 public static boolean m8()
  {
  System.out.println("ok");
  return false;
  }
//non static methods
 public byte m9()
  {
  System.out.println("Ram");
  return 2;
  }
 public short m10()
  {
  System.out.println("Sita");
  return 981;
  }
 public int m11()
  {
  System.out.println("Radha");
  return 15643;
  }
 public long m12()
  {
  System.out.println("Krishna");
  return 175457;
  }
 public float m13()
  {
  System.out.println("Shiv");
  return 13.3f;
  }
 public double m14()
  {
  System.out.println("Sati");
  return 9.88d;
  }
 public char m15()
  {
  System.out.println("Lakshmi");
  return 'T';
  }
 public boolean m16()
  {
  System.out.println("Saraswati");
  return true;
  }
   
 public static void main(String[]args)
{
  //calling methods directly
   Retdata v=new Retdata();
   m1();
   m2();
   m3();
   m4();
   m5();
   m6();
   m7();
   m8();
   v.m9();
   v.m10();
   v.m11();
   v.m12();
   v.m13();
   v.m14();
   v.m15();
   v.m16();

  //using print statement
   System.out.println(m1());
   System.out.println(m2());
   System.out.println(m3());
   System.out.println(m4());
   System.out.println(m5());
   System.out.println(m6());
   System.out.println(m7());
   System.out.println(m8());
   System.out.println(v.m9());
   System.out.println(v.m10());
   System.out.println(v.m11());   
   System.out.println(v.m12());
   System.out.println(v.m13());
   System.out.println(v.m14());
   System.out.println(v.m15());
   System.out.println(v.m16());

 //usingvariable initi

  //static methods
  byte x1=m1();
  System.out.println(x1); 
  System.out.println(x1); 


  short x2=m2();
  System.out.println(x2); 
  System.out.println(x2); 

  int x3=m3();
  System.out.println(x3); 
  System.out.println(x3); 


  long x4=m4();
  System.out.println(x4);
  System.out.println(x4); 
 

  float x5=m5();
  System.out.println(x5); 
  System.out.println(x5); 

  double x6=m6();
  System.out.println(x6); 
  System.out.println(x6); 


  char x7=m7();
  System.out.println(x7); 
  System.out.println(x7); 

  boolean x8=m8();
  System.out.println(x8); 
  System.out.println(x8); 

  //non static methods
  byte x9=v.m9();
  System.out.println(x9); 
  System.out.println(x9); 


  short x10=v.m10();
  System.out.println(x10); 
  System.out.println(x10); 

  int x11=v.m11();
  System.out.println(x11); 
  System.out.println(x11); 


  long x12=v.m12();
  System.out.println(x12);
  System.out.println(x12); 
 

  float x13=v.m13();
  System.out.println(x13); 
  System.out.println(x5); 

  double x14=v.m14();
  System.out.println(x14); 
  System.out.println(x14); 


  char x15=v.m15();
  System.out.println(x15); 
  System.out.println(x15); 

  boolean x16=v.m16();
  System.out.println(x16); 
  System.out.println(x16); 


}


}