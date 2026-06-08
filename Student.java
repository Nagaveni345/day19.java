/*class Employee
{
private int salary;
void setSalary(int S)
{
salary =S;
}
int getsalary()
{
return salary;
}
}
class Demo
{
public static void main(String[]args)
{
Employee e=new Employee();
e.setSalary(50000);
System.out.println(e.getsalary());
}
}*/
class Student
{
private int id;
private int marks ;
void setData(int i,int m)
{
id=i;
marks=m;
}
void getData()
{
System.out.println(id+" "+marks);
}
}
class Demo
{
public static void main(String[]args)
{
Student e=new Student();
e.setData(101,50000);
e.getData();
}
}
