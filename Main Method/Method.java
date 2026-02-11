class Method
{
   public static void m1(byte[] a1,short[] b1)
 {
  System.out.println(a1);
  }

 public static void m2(short[] a2,int[] b2)
{
  System.out.println("hi");
}

 public static void m3( int[] a3,long[] b3)
{
  System.out.println("hello");
}

 public static void m4( long[] a4, double[]b4)
{
  System.out.println("yes");
}

 public static void m5( double[] a5,float[] b5)
{
  System.out.println("no");
}

 public static void m6(float[] a6,char[] b6)
{
  System.out.println("yup");
}

 public static void m7( char[] a7,String[] b7)
{
  System.out.println("nope");
}

 public static void m8( String[] a8,byte[]b8)
{
  System.out.println("true");
}

 public static void m9( byte[] a9,int[] b9)
{
  System.out.println("false");
}

 public static void m10( byte[] a10,long[] b10)
{
  System.out.println("what");
}

 public static void m11( byte[] a11,double[] b11)
{
  System.out.println("why");
}

 public static void m12( byte[] a12,float[] b12)
{
  System.out.println("how");
}

 public static void m13( byte[] a13,char[] b13)
{
  System.out.println("who");
}

 public static void m14( byte[] a14,short[] b14,int[]c14)
{
  System.out.println("so");
}


 public static void m15( short[] a15,int[] b15,long[]c15)
{
  System.out.println("Nepal");
}

 public static void m16( int[] a16,long[] b16,double[]c16)
{
  System.out.println("India");
}

 public static void m17( long[] a17,double[]b17,float[]c17)
{
  System.out.println("Bhutan");
}

 public static void m18( double[] a18,float[] b18,char[]c18)
{
  System.out.println("Pakistan");
}

 public static void m19( float[] a19,char[] b19,String[]c19)
{
  System.out.println("U.S.A");
}

 public static void m20( char[] a20,String[] b20,byte[]c20)
{
  System.out.println("Japan");
}




  
 public static void main(String[]args)
  {
   byte[] a={1,2,3,4,5};
   short[] b={123,234,345,456,567};
   int[] c={111111,222222,333333,444444,555555};
   long[] d={111111222222l,222222333333l,333333444444l,444444555555l,555555666666l};
   double[] e={1.111d,1.222d,1.333d,1.444d,1.555d};
   float[] f={1.1f,1.2f,1.3f,1.4f,1.5f};
   char[] g={'A','1','%','a','$'};
   String[] s={"ram","1","1.3","true","1000"};

   m1(a,b);
   m2(b,c);   
   m3(c,d);
   m4(d,e);
   m5(e,f);
   m6(f,g);
   m7(g,s);
   m8(s,a);
   m9(a,c);
   m10(a,d);
   m11(a,e);
   m12(a,f);
   m13(a,g);
   m14(a,b,c);
   m15(b,c,d);
   m16(c,d,e);
   m17(d,e,f);
   m18(e,f,g);
   m19(f,g,s);
   m20(g,s,a);
 

  
}
}