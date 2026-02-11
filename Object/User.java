class User
  {

   static String app_name;
   static float update=4.0f;
   int user_id;
   boolean is_13_plus;
   char gender='M';

   public static float app_version;
   public static boolean is_free=false;
   public int user_age=15;
   public String user_name;

   private static double fee;
   private static short development_year=1999;
   private byte activity_hr=5;
   private boolean is_online;

   protected static short max_users=888;
   protected static int platform_id;
   protected String email;
   protected long ph_no=8888888888l;

   static void appdetails()
   {
   System.out.println(app_name);
   System.out.println(update);
   }
   
   void userdetails()
   {
   System.out.println(user_id);
   System.out.println(is_13_plus);
   }
   
   public static void pub1()
  {
   System.out.println(app_version);
   System.out.println(is_free);
   }

   public void pub2()
   {
   System.out.println(user_age);
   System.out.println(user_name);
   }
   

   private static void pvt1()
   {
    System.out.println(fee);
    System.out.println(development_year);
   }

   private void pvt2()
   {
   System.out.println(activity_hr);
   System.out.println(is_online);
   }


   protected static void pro1()
   {
   System.out.println(max_users);
   System.out.println(platform_id);
   }

   protected void pro2()
   {
   System.out.println(email);
   System.out.println(ph_no);

    }

  //accessing static and non static members in non static method
   public void m1()
   {
    System.out.println(app_name);
    System.out.println(is_free=false);
    System.out.println(user_age);
    System.out.println(user_name);    
    System.out.println(fee);
    System.out.println(development_year);
    System.out.println(activity_hr);
    System.out.println(is_online);
    System.out.println(max_users);
    System.out.println(platform_id);
    System.out.println(email);    
    System.out.println(ph_no);
   
   appdetails();
   userdetails();
   }
//static method
 public static void m2()
{
   String app_name="myntra";
   float update=8.0f;
   int user_id=456;
   boolean is_13_plus=true;
   char gender='f';

   float app_version=8.0f;
   boolean is_free=true;
   int user_age=17;
   String user_name="ram";

   double fee=888.00f;
   short development_year=1899;
   byte activity_hr=9;
   boolean is_online=false;

   short max_users=808;
   int platform_id=789;
   String email="ram123@gmail.com";
   long ph_no=8888988888l;

 //accessing static method directly
   System.out.println(app_name);
   System.out.println(update);
   System.out.println(app_version);
   System.out.println(is_free);
   System.out.println(fee);
   System.out.println(development_year);
   System.out.println(max_users);
   System.out.println(platform_id);
   appdetails();
   pub1();
   pvt1();
   pro1();  

//using object reference
   User u=new User();
   System.out.println(u.app_name);
   System.out.println(u.update);
   System.out.println(u.app_version);
   System.out.println(u.is_free);
   System.out.println(u.fee);
   System.out.println(u.development_year);
   System.out.println(u.max_users);
   System.out.println(u.platform_id);
   u.appdetails();
   u.pub1();
   u.pvt1();
   u.pro1();

//using class name
   System.out.println(User.app_name);
   System.out.println(User.update);
   System.out.println(User.app_version);
   System.out.println(User.is_free);
   System.out.println(User.fee);
   System.out.println(User.development_year);
   System.out.println(User.max_users);
   System.out.println(User.platform_id);
   User.appdetails();
   User.pub1();
   User.pvt1();
   User.pro1();  

//accessing non static using object reference
   System.out.println(u.user_id);
   System.out.println(u.is_13_plus);
   System.out.println(u.user_age);
   System.out.println(u.user_name);
   System.out.println(u.activity_hr);
   System.out.println(u.is_online);
   System.out.println(u.email);
   System.out.println(u.ph_no);
   u.userdetails();
   u.pub2();
   u.pvt2();
   u.pro2();
}
 public void m3()
{  
//accessing static method directly
   System.out.println(app_name);
   System.out.println(update);
   System.out.println(app_version);
   System.out.println(is_free);
   System.out.println(fee);
   System.out.println(development_year);
   System.out.println(max_users);
   System.out.println(platform_id);
   appdetails();
   pub1();
   pvt1();
   pro1(); 


//using object reference
   User u=new User();
   System.out.println(u.app_name);
   System.out.println(u.update);
   System.out.println(u.app_version);
   System.out.println(u.is_free);
   System.out.println(u.fee);
   System.out.println(u.development_year);
   System.out.println(u.max_users);
   System.out.println(u.platform_id);
   u.appdetails();
   u.pub1();
   u.pvt1();
   u.pro1();

//using class name
   System.out.println(User.app_name);
   System.out.println(User.update);
   System.out.println(User.app_version);
   System.out.println(User.is_free);
   System.out.println(User.fee);
   System.out.println(User.development_year);
   System.out.println(User.max_users);
   System.out.println(User.platform_id);
   User.appdetails();
   User.pub1();
   User.pvt1();
   User.pro1();  

//accessing non static using this keyword
   System.out.println(this.user_id);
   System.out.println(this.is_13_plus);
   System.out.println(this.user_age);
   System.out.println(this.user_name);
   System.out.println(this.activity_hr);
   System.out.println(this.is_online);
   System.out.println(this.email);
   System.out.println(this.ph_no);
   this.userdetails();
   this.pub2();
   this.pvt2();
   this.pro2();


//accessing non static using object reference
   System.out.println(u.user_id);
   System.out.println(u.is_13_plus);
   System.out.println(u.user_age);
   System.out.println(u.user_name);
   System.out.println(u.activity_hr);
   System.out.println(u.is_online);
   System.out.println(u.email);
   System.out.println(u.ph_no);
   u.userdetails();
   u.pub2();
   u.pvt2();
   u.pro2();
}

 public static User mu()
{
 User n= new User();
 System.out.println(n);
 return n;
}
   public static void main(String[] args)
    {
     new User();
     new User();
     new User();
     new User();
     new User();

   System.out.println(new User());
   System.out.println(new User());
   System.out.println(new User());
   System.out.println(new User());
   System.out.println(new User());
  
   User x1=new User();
   User x2=new User();
   User x3=new User();
   User x4=new User();
   User x5=new User();

   System.out.println(x1);
   System.out.println(x2);
   System.out.println(x3);
   System.out.println(x4);
   System.out.println(x5);

   User e = new User();

   System.out.println(app_name);
   System.out.println(update);
   System.out.println(e.user_id);
   System.out.println(e.is_13_plus);
   System.out.println(e.gender);

   appdetails();
   e.userdetails();

   pub1();
   e.pub2();
   pvt1();
   e.pvt2();
   pro1();
   e.pro2();
   e.m1();
   m2();
   e.m3();
   User.mu();
   

 }

 }    

    
     