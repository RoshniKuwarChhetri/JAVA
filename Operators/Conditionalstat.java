class Conditionalstat
{ 
 	public static void main(String[]args)

	{
  int a=0;
  char ch='A';
  int c=90;
  int d=30; 
  System.out.println(c>=0?"positive":"negative");
  String x1=(c>=0?"positive":"negative");
  System.out.println(x1);
  
  System.out.println(c>d?"1st is greater":"1st is not greater");
  String x2=(c>d?"1st is greater":"1st is not greater");
  System.out.println(x2);
  
  System.out.println(a==0?"no. is zero":"no. is not zero");
  String x3=(a==0?"no. is zero":"no. is not zero");
  System.out.println(x3);

  System.out.println(a!=0?"no. is not zero":"no. is zero");
  String x4=(a!=0?"no. is not zero":"no. is zero");
  System.out.println(x4);

  System.out.println(a>=50 && c<=100?"no. is between 50 and 100":"no. is not between 50 and 100");
  String x5=(a>=50 && c<=100?"no. is between 50 and 100":"no. is not between 50 and 100");
  System.out.println(x6);

  System.out.println(a%5==0?"no. is divisible by 5":"no. is not divisible by 5");
  String x6=(a%5==0?"no. is divisible by 5":"no. is not divisible by 5");
  System.out.println(x6);
  
  System.out.println(a/2==0?"even":"not even");
  String x7=(a%2==0?"even":"not even");
  System.out.println(x7);

  System.out.println(a%2==1?"odd":"not odd");
  String x8=(a%2==1?"odd":"not odd");
  System.out.println(x8);

  System.out.println(a%2==0 && a%3==0?"divisible by 6":"not divisible by 6");
  String x9=(a%2==0 && a%3==0?"divisible by 6":"not divisible by 6");
  System.out.println(x9);

  System.out.println(ch>='A' && ch<='Z'?"character is uppercase":"character is not uppercase");
  String x10=(ch>='A' && ch<='Z'?"character is uppercase":"character is not uppercase");
  System.out.println(x10);

  System.out.println(ch>='a' && ch<='z'?"character is lowercase":"character is not lowercase");
  String x11=(ch>='a' && ch<='z'?"character is lowercase":"character is not lowercase");
  System.out.println(x11);

  System.out.println(ch=='A' && ch=='E' && ch=='I'&& ch=='O' && ch=='U'?"character is uppercase vowel":"character is not uppercase vowel"); 
  String x12=(ch=='A' && ch=='E' && ch=='I'&& ch=='O' && ch=='U'?"character is uppercase vowel":"character is not uppercase vowel");
  System.out.println(x12);

  System.out.println(ch=='a' && ch=='e' && ch=='i'&& ch=='o' && ch=='u'?"character is lowercase vowel":"character is not lowercase vowel"); 
  System.out.println(ch>='A' && ch<='Z' && ch!='A' || ch!='E' || ch!='I' || ch!='O' || ch!='U'? "uppercase consonant": "not an uppercase consonant");
  System.out.println(ch>='a' && ch<='z' && ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u'? "lowercase consonant": "not an lowercase consonant");
  System.out.println(ch>='1' && ch<='9'? "is a digit character": "is not a digit character");
  System.out.println(ch==' '? "character has space":"character has no space");
  System.out.println(ch=='*'? "character is *":"character is not *");

	}
}






  
