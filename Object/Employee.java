class Employee
  {
   
   static String company_name="Google";
   static byte paid_leave=3;
   double salary =1000.00;
   char gender;
   int phone_no;

   public static int company_id=2345;
   public static boolean is_hiring;
   public char blood_group='B';
   public int bonus; 
   

   private static double taxrate;
   private static String company_type="private";
   private String deptname="HR";
   private float experience;
   

   protected static byte max_leave=5;
   protected static String location;
   protected float attendence_percentage;
   protected int leave_taken=4;
 
   public static void companydetails()
   {
    System.out.println(company_name);
    System.out.println(paid_leave);
   }

   public void employeedetails()
   {
    System.out.println(salary);
    System.out.println(gender);
   }

   public static void pub1()
   {
     System.out.println(company_id);
     System.out.println(is_hiring);
    }

    public void pub2()
    {
     System.out.println(gender);
     System.out.println(salary);
    }
 
    private static void pvt1()
    {
     System.out.println(taxrate);
     System.out.println(company_type);
    }

    private void pvt2()
    {
     System.out.println(deptname);
     System.out.println(leave_taken);
    }
     
    protected static void pro1()
    {
    System.out.println(max_leave);
    System.out.println(location);
    }

    protected  void pro2()
    {
    System.out.println(attendence_percentage);
    System.out.println(leave_taken); 
    }

  //accessing static and non static members in non static method directly
   public void m1()
   {
    System.out.println(company_id);
    System.out.println(is_hiring);
    System.out.println(blood_group);
    System.out.println(bonus);    
    System.out.println(taxrate);
    System.out.println(company_type);
    System.out.println(deptname);
    System.out.println(experience);
    System.out.println(max_leave);
    System.out.println(location);
    System.out.println(attendence_percentage);    
    System.out.println(leave_taken);
   
   companydetails();
   employeedetails();
   }
 
  //accessing static members in static method
   public static void m2()
   {
     String company_name="Amazon";
     byte paid_leave=2;
     int company_id=2395;
     boolean is_hiring=true;
     double taxrate=33d;
     String company_type="public";
     byte max_leave=8;
     String location="delhi";

    //accessing local variable
    System.out.println(company_name);
    System.out.println(paid_leave);     
    System.out.println(company_id);
    System.out.println(is_hiring);     
    System.out.println(taxrate);
    System.out.println(company_type);
    System.out.println(max_leave);
    System.out.println(location);

    //using obj reference keyword
    Employee s= new Employee();
    System.out.println(s.company_name);
    System.out.println(s.paid_leave);     
    System.out.println(s.company_id);
    System.out.println(s.is_hiring);     
    System.out.println(s.taxrate);
    System.out.println(s.company_type);
    System.out.println(s.max_leave);
    System.out.println(s.location);
    s.companydetails();
    s.pub1();
    s.pvt1();
    s.pro1();

    
}

  //accessing static members in non static method
   public void m3()
   {
     
    //accessing local variable
    System.out.println(company_name);
    System.out.println(paid_leave);     
    System.out.println(company_id);
    System.out.println(is_hiring);     
    System.out.println(taxrate);
    System.out.println(company_type);
    System.out.println(max_leave);
    System.out.println(location);

    //using obj regerence keyword
    Employee s= new Employee();
    System.out.println(s.company_name);
    System.out.println(s.paid_leave);     
    System.out.println(s.company_id);
    System.out.println(s.is_hiring);     
    System.out.println(s.taxrate);
    System.out.println(s.company_type);
    System.out.println(s.max_leave);
    System.out.println(s.location);
    s.companydetails();
    s.pub1();
    s.pvt1();
    s.pro1();

    //using this keyword
    System.out.println(this.company_name);
    System.out.println(this.paid_leave);     
    System.out.println(this.company_id);
    System.out.println(this.is_hiring);     
    System.out.println(this.taxrate);
    System.out.println(this.company_type);
    System.out.println(this.max_leave);
    System.out.println(this.location);
    this.companydetails();
    this.pub1();
    this.pvt1();
    this.pro1();
}
    //accessing non static members in static method
    public static void m4()
    {
     double salary =100.00;
     char gender='M';
     char blood_group='A';
     int bonus=9000;
     String deptname="IT";
     float experience=2.2f;
     float attendence_percentage=88f; 
     int leave_taken=4;  
 
    //using object reference
     Employee x=new Employee();
     System.out.println(x.salary);
     System.out.println(x.gender);
     System.out.println(x.blood_group);  
     System.out.println(x.bonus); 
     System.out.println(x.deptname);
     System.out.println(x.experience);
     System.out.println(x.attendence_percentage);    
     System.out.println(x.leave_taken);

     //directly
     System.out.println(salary);
     System.out.println(gender);
     System.out.println(blood_group);  
     System.out.println(bonus); 
     System.out.println(deptname);
     System.out.println(experience);
     System.out.println(attendence_percentage);    
     System.out.println(leave_taken);    
  }
  
    //accesing non static members in non static method
     
   public void m5()
   {
     String company_name="Amazon";
     byte paid_leave=2;
     int company_id=2395;
     boolean is_hiring=true;
     double taxrate=33d;
     String company_type="public";
     byte max_leave=8;
     String location="delhi";

    //accessing local variable
    System.out.println(company_name);
    System.out.println(paid_leave);     
    System.out.println(company_id);
    System.out.println(is_hiring);     
    System.out.println(taxrate);
    System.out.println(company_type);
    System.out.println(max_leave);
    System.out.println(location);

    //using obj regerence keyword
    Employee s= new Employee();
    System.out.println(s.company_name);
    System.out.println(s.paid_leave);     
    System.out.println(s.company_id);
    System.out.println(s.is_hiring);     
    System.out.println(s.taxrate);
    System.out.println(s.company_type);
    System.out.println(s.max_leave);
    System.out.println(s.location);
    s.companydetails();
    s.pub1();
    s.pvt1();
    s.pro1();

  //using this keyword
    System.out.println(this.company_name);
    System.out.println(this.paid_leave);     
    System.out.println(this.company_id);
    System.out.println(this.is_hiring);     
    System.out.println(this.taxrate);
    System.out.println(this.company_type);
    System.out.println(this.max_leave);
    System.out.println(this.location);
    this.companydetails();
    this.pub1();
    this.pvt1();
    this.pro1();

    
}
public static Employee me()
{
  Employee c=new Employee();
   System.out.println(c);
   return c;
}

   public static void main(String[] args)
    {
  //creating new object
     new Employee();
     new Employee();
     new Employee();
     new Employee();
     new Employee();

 //printing new object
   System.out.println(new Employee());
   System.out.println(new Employee());
   System.out.println(new Employee());
   System.out.println(new Employee());
   System.out.println(new Employee());

   //storing reference
   Employee x1=new Employee();
   Employee x2=new Employee();
   Employee x3=new Employee();
   Employee x4=new Employee();
   Employee x5=new Employee();

 //printing reference
   System.out.println(x1);
   System.out.println(x2);
   System.out.println(x3);
   System.out.println(x4);
   System.out.println(x5);

   Employee b=new Employee();
   
   System.out.println(company_name);
   System.out.println(paid_leave);
   System.out.println(b.salary);
   System.out.println(b.gender);
   System.out.print(b.phone_no);   

   companydetails();
   b.employeedetails();

   pub1();
   b.pub2();

   pvt1();
   b.pvt2();

   pro1();
   b.pro2();

   b.m1();
   m2();
   b.m3();
   m4();
   b.m5();
   Employee.me();
   
 }


 }    

    
     