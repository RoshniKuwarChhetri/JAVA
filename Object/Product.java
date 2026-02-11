class Product
  {
    static String name;
    static boolean is_available=true;
    static byte company_rating=3;
    byte customer_rating=2;
    double price;

   static void companydetails()
   {
    System.out.println(name);
    System.out.println(is_available); 
   }

   void productdetails()
   {
    System.out.println(customer_rating);
    System.out.println(price);
   }

    public static String cname;
    public static int brand_rank=678;
    public double discount_price=60;
    public short product_code;

    private static byte delivery_days=7;
    private static short delivery_charges;
    private boolean chemiacl_free=true;
    private int manufacturing_year;

    protected static int company_formation_year=1998;
    protected static short brand_count;
    protected int expiry_year=2026;
    protected long barcode;   

    public static void pub1()
    {
    System.out.println(cname);
    System.out.println(brand_rank);
    }

    public void pub2()
    {
    System.out.println(discount_price);
    System.out.println(product_code);
    }
    
    private static void pvt1()
    {
    System.out.println(delivery_days);
    System.out.println(delivery_charges);
    }
   
    private void pvt2()
    {
    System.out.println(chemiacl_free);
    System.out.println(manufacturing_year);
    }
  
    protected static void pro1()
    {
    System.out.println(company_formation_year);
    System.out.println(brand_count);
    }

    protected void pro2()
    {
    System.out.println(expiry_year);
    System.out.println(barcode);
    }

  //accessing static and non static members in non static method
   public void m1()
   {
    System.out.println(cname);
    System.out.println(brand_rank);
    System.out.println(discount_price);
    System.out.println(product_code);    
    System.out.println(delivery_days);
    System.out.println(delivery_charges);
    System.out.println(chemiacl_free);
    System.out.println(manufacturing_year);
    System.out.println(company_formation_year);
    System.out.println(brand_count);
    System.out.println(expiry_year);    
    System.out.println(barcode);
   
   companydetails();
   productdetails();
   }
 
   
   public static void m2()
   {
   String name="radha";
    boolean is_available=false;
    String cname="Google";
    int brand_rank=987;
    byte delivery_days=4;
    short delivery_charges=99;
    int company_formation_year=1888;
    short brand_count=98;

   //accessing static members in static method directly
    System.out.println(name);
    System.out.println(is_available); 
    System.out.println(cname);
    System.out.println(brand_rank);
    System.out.println(delivery_days);
    System.out.println(delivery_charges);
    System.out.println(company_formation_year);
    System.out.println(brand_count);
    companydetails();
    pub1();    
    pvt1();
    pro1();

   //accessing static members in static method using class name
    System.out.println(Product.name);
    System.out.println(Product.is_available); 
    System.out.println(Product.cname);
    System.out.println(Product.brand_rank);
    System.out.println(Product.delivery_days);
    System.out.println(Product.delivery_charges);
    System.out.println(Product.company_formation_year);
    System.out.println(Product.brand_count);
    Product.companydetails();
    Product.pub1();    
    Product.pvt1();
    Product.pro1();
 
   //accessing static members in static method using object reference
    Product P=new Product();
    System.out.println(P.name);
    System.out.println(P.is_available); 
    System.out.println(P.cname);
    System.out.println(P.brand_rank);
    System.out.println(P.delivery_days);
    System.out.println(P.delivery_charges);
    System.out.println(P.company_formation_year);
    System.out.println(P.brand_count);
    P.companydetails();
    P.pub1();    
    P.pvt1();
    P.pro1();


  //accessing non static members in static method using object reference
    Product p=new Product();
    System.out.println(p.discount_price);
    System.out.println(p.product_code);
    System.out.println(p.chemiacl_free);
    System.out.println(p.manufacturing_year);
    System.out.println(p.expiry_year);
    System.out.println(p.barcode);
    System.out.println(p.customer_rating);
    System.out.println(p.price);
    p.productdetails();
    p.pub2();    
    p.pvt2();
    p.pro2();


}

   public void m3()
   {
   //accessing static members in non static method using object reference
    Product P=new Product();
    System.out.println(P.name);
    System.out.println(P.is_available); 
    System.out.println(P.cname);
    System.out.println(P.brand_rank);
    System.out.println(P.delivery_days);
    System.out.println(P.delivery_charges);
    System.out.println(P.company_formation_year);
    System.out.println(P.brand_count);
    P.companydetails();
    P.pub1();    
    P.pvt1();
    P.pro1();

   //accessing static members in non static method using this keyword
    System.out.println(this.name);
    System.out.println(this.is_available); 
    System.out.println(this.cname);
    System.out.println(this.brand_rank);
    System.out.println(this.delivery_days);
    System.out.println(this.delivery_charges);
    System.out.println(this.company_formation_year);
    System.out.println(this.brand_count);
    this.companydetails();
    this.pub1();    
    this.pvt1();
    this.pro1();

   //accessing static members in non static method using classname
    System.out.println(Product.name);
    System.out.println(Product.is_available); 
    System.out.println(Product.cname);
    System.out.println(Product.brand_rank);
    System.out.println(Product.delivery_days);
    System.out.println(Product.delivery_charges);
    System.out.println(Product.company_formation_year);
    System.out.println(Product.brand_count);
    Product.companydetails();
    Product.pub1();    
    Product.pvt1();
    Product.pro1();

  //accessing non static members in non static method using object reference
    Product p=new Product();
    System.out.println(p.discount_price);
    System.out.println(p.product_code);
    System.out.println(p.chemiacl_free);
    System.out.println(p.manufacturing_year);
    System.out.println(p.expiry_year);
    System.out.println(p.barcode);
    System.out.println(p.customer_rating);
    System.out.println(p.price);
    p.productdetails();
    p.pub2();    
    p.pvt2();
    p.pro2();

  //accessing non static members in static method using this keyword
    
    System.out.println(this.discount_price);
    System.out.println(this.product_code);
    System.out.println(this.chemiacl_free);
    System.out.println(this.manufacturing_year);
    System.out.println(this.expiry_year);
    System.out.println(this.barcode);
    System.out.println(this.customer_rating);
    System.out.println(this.price);
    this.productdetails();
    this.pub2();    
    this.pvt2();
    this.pro2();
   
}

public static Product mp()
{
  Product c=new Product();
   System.out.println(c);
   return c;
}
   public static void main(String[] args)
    {
     new Product();
     new Product();
     new Product();
     new Product();
     new Product();
    
   System.out.println(new Product());
   System.out.println(new Product());
   System.out.println(new Product());
   System.out.println(new Product());
   System.out.println(new Product());
  
   Product x1=new Product();
   Product x2=new Product();
   Product x3=new Product();
   Product x4=new Product();
   Product x5=new Product();

   System.out.println(x1);
   System.out.println(x2);
   System.out.println(x3);
   System.out.println(x4);
   System.out.println(x5);

   Product c=new Product();

   System.out.println(name);
   System.out.println(is_available=true);
   System.out.print(company_rating);
   System.out.print(c.customer_rating);
   System.out.print(c.price);

   companydetails();
   c.productdetails();
   pub1();
   c.pub2();
   pvt1();
   c.pvt2();
   pro1();
   c.pro2();

   c.m1();
     m2();
   c.m3();
   Product.mp();
  
  
 }

 }    

    
     