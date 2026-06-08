class Employee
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
}
