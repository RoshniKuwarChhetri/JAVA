class Retvoid
//static methods
{ 
 public static void m1()
{
 System.out.println("hi");
 return;
}
 public static void m2()
{
 System.out.println("hello");
 return;
}
 public static void m3()
{
 System.out.println("how are you");
 return;
}
 public static void m4()
{
 System.out.println("nice to meet you");
 return;
}
 public static void m5()
{
 System.out.println("see you soon");
 return;
}
  // non static method
 public void m6()
{
 System.out.println("bye");
 return;
}
 public void m7()
{
 System.out.println("thank you");
 return;
}
 public void m8()
{
 System.out.println("no problem");
 return;
}
 public void m9()
{
 System.out.println("no thanks");
 return;
}
 public void m10()
{
 System.out.println("never mind");
 return;
}

  public static void main(String[] args)
{
  Retvoid v=new Retvoid();
  m1();
  m2();
  m3();
  m4();
  m5();
  v.m6();
  v.m7();
  v.m8();
  v.m9();
  v.m10();
  m1();

}


}

