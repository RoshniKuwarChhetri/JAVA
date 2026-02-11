class Customer
  {
   
   static String company_name;
   static long helpline =8888888888l;
   char gender= 'F';
   String customer_name;
   static boolean are_you_18_plus;


   public static String website="www.myntra.com";
   public static double taxrate;
   public long phone_no=9999999999l;
   public int age;

   private static char currency;
   private static double discountrate=44.4;
   private String address;
   private byte rating=5;
   
   protected static String tc;
   protected static short delivery_chardes=90;
   protected boolean is_female;
   protected int purchase_amount=2000;


   static void companydetails()

   {
   System.out.println(company_name);
   System.out.println(helpline);
   }

   void customerdetails()
   {
   System.out.println(customer_name);
   System.out.println(are_you_18_plus);
   }
  

   public static void pub1()
   {
   System.out.println(website);
   System.out.println(taxrate);
   }

   public void pub2()
   {
   System.out.println(phone_no);
   System.out.println(age);
   }
   

   private static void pvt1()
   {
    System.out.println(currency);
    System.out.println(discountrate);
   }

   private void pvt2()
   {
   System.out.println(address);
   System.out.println(rating);
   }


   protected static void pro1()
   {
   System.out.println(tc);
   System.out.println(delivery_chardes);
   }

   protected void pro2()
   {
   System.out.println(is_female);
   System.out.println(purchase_amount);

    }


  //accessing static and non static members in non static method
   public void m1()
   {
    System.out.println(website);
    System.out.println(taxrate);
    System.out.println(phone_no);
    System.out.println(age);    
    System.out.println(currency);
    System.out.println(discountrate);
    System.out.println(address);
    System.out.println(rating);
    System.out.println(tc);
    System.out.println(delivery_chardes);
    System.out.println(is_female);    
    System.out.println(purchase_amount);
   
   companydetails();
   customerdetails();
}
  //static method
  public static void m2()
  { 
//accessing directly
     website="www.amazon.com";
     double taxrate=25;
     char currency='$';
     double discountrate=47.9;
     String tc=("only female");
     short delivery_chardes=40;

   System.out.println(website);
   System.out.println(taxrate);
   System.out.println(currency);
   System.out.println(discountrate);
   System.out.println(tc);
   System.out.println(delivery_chardes);
   companydetails();
   pub1();
   pvt1();
   pro1();

//access using object reference
  Customer z=new Customer();
   System.out.println(z.website);
   System.out.println(z.taxrate);
   System.out.println(z.currency);
   System.out.println(z.discountrate);
   System.out.println(z.tc);
   System.out.println(z.delivery_chardes);
   z.companydetails();
   z.pub1();
   z.pvt1();
   z.pro1();

//accessing using classname
   System.out.println(Customer.website);
   System.out.println(Customer.taxrate);
   System.out.println(Customer.currency);
   System.out.println(Customer.discountrate);
   System.out.println(Customer.tc);
   System.out.println(Customer.delivery_chardes);
   Customer.companydetails();
   Customer.pub1();
   Customer.pvt1();
   Customer.pro1();

// non static members
//object reference
   System.out.println(z.phone_no);
   System.out.println(z.age);
   System.out.println(z.phone_no);
   System.out.println(z.age);
   System.out.println(z.address);
   System.out.println(z.rating);
   System.out.println(z.is_female);
   System.out.println(z.purchase_amount);

}
//non static
   public void m3(){
//static members
   System.out.println(website);
   System.out.println(taxrate);
   System.out.println(currency);
   System.out.println(discountrate);
   System.out.println(tc);
   System.out.println(delivery_chardes);
   companydetails();
   pub1();
   pvt1();
   pro1();

//access using object reference
  Customer z=new Customer();
   System.out.println(z.website);
   System.out.println(z.taxrate);
   System.out.println(z.currency);
   System.out.println(z.discountrate);
   System.out.println(z.tc);
   System.out.println(z.delivery_chardes);
   z.companydetails();
   z.pub1();
   z.pvt1();
   z.pro1();

//accessing using classname
   System.out.println(Customer.website);
   System.out.println(Customer.taxrate);
   System.out.println(Customer.currency);
   System.out.println(Customer.discountrate);
   System.out.println(Customer.tc);
   System.out.println(Customer.delivery_chardes);
   Customer.companydetails();
   Customer.pub1();
   Customer.pvt1();
   Customer.pro1();

//accessing using this keyword
   System.out.println(this.website);
   System.out.println(this.taxrate);
   System.out.println(this.currency);
   System.out.println(this.discountrate);
   System.out.println(this.tc);
   System.out.println(this.delivery_chardes);
   this.companydetails();
   this.pub1();
   this.pvt1();
   this.pro1();

// non static members

//directly
   System.out.println(phone_no);
   System.out.println(age);
   System.out.println(phone_no);
   System.out.println(age);
   System.out.println(address);
   System.out.println(rating);
   System.out.println(is_female);
   System.out.println(purchase_amount);
   pub2();
   pvt2();
   pro2();

//object reference
   System.out.println(z.phone_no);
   System.out.println(z.age);
   System.out.println(z.phone_no);
   System.out.println(z.age);
   System.out.println(z.address);
   System.out.println(z.rating);
   System.out.println(z.is_female);
   System.out.println(z.purchase_amount);
   z.pub2();
   z.pvt2();
   z.pro2();

//this keywors
   System.out.println(this.phone_no);
   System.out.println(this.age);
   System.out.println(this.phone_no);
   System.out.println(this.age);
   System.out.println(this.address);
   System.out.println(this.rating);
   System.out.println(this.is_female);
   System.out.println(this.purchase_amount);
   this.pub2();
   this.pvt2();
   this.pro2();

   }
   
public static Customer mc()
{
  Customer c=new Customer();
   System.out.println(c);
   return c;
}
   public static void main(String[] args)
    {
    //creating new object 
     new Customer();
     new Customer();
     new Customer();
     new Customer();
     new Customer();
    
   //printing new object
   System.out.println(new Customer());
   System.out.println(new Customer());
   System.out.println(new Customer());
   System.out.println(new Customer());
   System.out.println(new Customer());
  
        
 
  //storing reference
   Customer x1=new Customer();
   Customer x2=new Customer();
   Customer x3=new Customer();
   Customer x4=new Customer();
   Customer x5=new Customer();

   //printing reference
   System.out.println(x1);
   System.out.println(x2);
   System.out.println(x3);
   System.out.println(x4);
   System.out.println(x5);

  
 Customer c=new Customer();
  


 // printing  static and non ststic variable
  System.out.println(company_name);
  System.out.println(helpline);
  System.out.println(c.gender);
  System.out.println(c.customer_name);
  System.out.println(c.are_you_18_plus);
  
  companydetails();
  c.customerdetails();
  
  pub1();
  c.pub2();

  pvt1();
  c.pvt2();

  pro1();
  c.pro2();

  c.m1();
  m2();
  c.m3();
  Customer.mc();
 

  

 }

 }    

    
     