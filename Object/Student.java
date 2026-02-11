class Student
  {   
     static String school_name;
     static int percent=33;
     byte age;
     char section='A';
     boolean is_pass;

    public static int school_code;
    public static boolean bus_available=true;
    public float height;
    public short weight=66;

    private static short school_rank=4;
    private static byte total_teachers;
    private short standard=9;
    private int fee;

    protected static boolean uniform_required=false;
    protected static short establishement_year;
    protected short student_id;
    protected boolean hostler=false;

    static void schooldetails()
    {
    System.out.println(school_name);
    System.out.println(percent); 
    }
    
    void studentdetails()
    {
     System.out.println(section);
     System.out.println(is_pass);
    }
 
    public static void pub1()
    {
     System.out.println(school_code);
     System.out.println(bus_available);
    }
   
    public void pub2()
    {
     System.out.println(height);
     System.out.println(weight);
    }

     
    private static void pvt1()
    {
     System.out.println(school_rank);
     System.out.println(total_teachers);
    }
   
    private void pvt2()
    {
     System.out.println(standard);
     System.out.println(fee);    
    }

    protected static void pro1()
    {
     System.out.println(uniform_required);
     System.out.println(establishement_year); 
    }
  
    protected void pro2()
   {
     System.out.println(student_id);
     System.out.println(hostler); 
    }

  //accessing static and non static members in non static method
   public void m1()
   {
    System.out.println(school_code);
    System.out.println(bus_available);
    System.out.println(height);
    System.out.println(weight);    
    System.out.println(school_rank);
    System.out.println(total_teachers);
    System.out.println(standard);
    System.out.println(fee);
    System.out.println(uniform_required);
    System.out.println(establishement_year);
    System.out.println(student_id);    
    System.out.println(hostler);
   
    schooldetails();
    studentdetails();

   }

  public static void m2()
{
  int school_code=999;
  boolean bus_available=false;
  short school_rank=6;
  byte total_teachers=7;
  boolean uniform_required=true;
  short establishement_year=1999;


//accesing static members directly
     System.out.println(school_code);
     System.out.println(bus_available);
     System.out.println(school_rank);
     System.out.println(total_teachers);  
     System.out.println(uniform_required);
     System.out.println(establishement_year);
     schooldetails();
     pub1();
     pvt1();
     pro1();

//accesing static members using object reference
     Student s=new Student();
     System.out.println(s.school_code);
     System.out.println(s.bus_available);
     System.out.println(s.school_rank);
     System.out.println(s.total_teachers);  
     System.out.println(s.uniform_required);
     System.out.println(s.establishement_year);
     s.schooldetails();
     s.pub1();
     s.pvt1();
     s.pro1();


//accesing static members using class name
     System.out.println(Student.school_code);
     System.out.println(Student.bus_available);
     System.out.println(Student.school_rank);
     System.out.println(Student.total_teachers);  
     System.out.println(Student.uniform_required);
     System.out.println(Student.establishement_year);
     Student.schooldetails();
     Student.pub1();
     Student.pvt1();
     Student.pro1();


 // accessing non static members using object reference
     Student n=new Student();
     System.out.println(n.height);
     System.out.println(n.weight);
     System.out.println(n.standard);
     System.out.println(n.fee); 
     System.out.println(n.student_id);
     System.out.println(n.hostler);  
     n.pub2();
     n.pvt2();
     n.pro2();
}
public static Student ms()
{
  Student c=new Student();
   System.out.println(c);
   return c;
}

    public void m3()
{
 
 
//accesing static members using class name
     System.out.println(Student.school_code);
     System.out.println(Student.bus_available);
     System.out.println(Student.school_rank);
     System.out.println(Student.total_teachers);  
     System.out.println(Student.uniform_required);
     System.out.println(Student.establishement_year);
     Student.schooldetails();
     Student.pub1();
     Student.pvt1();
     Student.pro1();
     pub2();
     pvt2();
     pro2();

//accesing static members using object reference
     Student s=new Student();
     System.out.println(s.school_code);
     System.out.println(s.bus_available);
     System.out.println(s.school_rank);
     System.out.println(s.total_teachers);  
     System.out.println(s.uniform_required);
     System.out.println(s.establishement_year);
     s.schooldetails();
     s.pub1();
     s.pvt1();
     s.pro1();

//accesing static members using this keyword
     System.out.println(this.school_code);
     System.out.println(this.bus_available);
     System.out.println(this.school_rank);
     System.out.println(this.total_teachers);  
     System.out.println(this.uniform_required);
     System.out.println(this.establishement_year);
     this.schooldetails();
     this.pub1();
     this.pvt1();
     this.pro1();

// accessing non static members using object reference
     Student n=new Student();

     System.out.println(n.height);
     System.out.println(n.weight);
     System.out.println(n.standard);
     System.out.println(n.fee); 
     System.out.println(n.student_id);
     System.out.println(n.hostler);  
     n.pub2();
     n.pvt2();
     n.pro2();

// accessing non static members using this keyword
     System.out.println(this.height);
     System.out.println(this.weight);
     System.out.println(this.standard);
     System.out.println(this.fee); 
     System.out.println(this.student_id);
     System.out.println(this.hostler);  
     this.pub2();
     this.pvt2();
     this.pro2();


}
    

    public static void main(String[] args)
    {
     new Student();
     new Student();
     new Student();
     new Student();
     new Student();
    
   System.out.println(new Student());
   System.out.println(new Student());
   System.out.println(new Student());
   System.out.println(new Student());
   System.out.println(new Student());
  
   Student x1=new Student();
   Student x2=new Student();
   Student x3=new Student();
   Student x4=new Student();
   Student x5=new Student();

   System.out.println(x1);
   System.out.println(x2);
   System.out.println(x3);
   System.out.println(x4);
   System.out.println(x5);
   
   Student d= new Student();

   System.out.println(school_name);
   System.out.println(percent);
   System.out.println(d.age);
   System.out.println(d.section);
   System.out.println(d.is_pass);

   schooldetails();
   d.studentdetails();
   pub1();
   d.pub2();
   pvt1();
   d.pvt2();
   pro1();
   d.pro2();

   d.m1();
   m2();
   d.m3();
   Student.ms();

 }

 }    

    
     