class Student
{
public static void student(int roll_no,int registration_no,float percentage,char gender,char blood_group)
{
  System.out.println(roll_no);
  System.out.println(registration_no);
  System.out.println(percentage);
  System.out.println(gender);
  System.out.println(blood_group);
}

public static void main(String[]args)
{
 student(123,456,66.7f,'M','A');
}
}