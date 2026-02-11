class Character
{
  public static char m1(char ch){
    if(ch>='A' && ch<='Z')
      { System.out.println("uppercase");
       return ch;
     }
  else if (ch>='a' && ch<+'z')
     {  System.out.println("lowercase");
      return ch;
     }

     else if(ch>='o'&& ch<+'z')
     {  System.out.println("digit");
      return ch;
     }

   else{System.out.println("special character");
     return ch;
}
}
  public static void main(String[]args){
     char ch='A';
     char x=m1(ch);
     
    }
  }
