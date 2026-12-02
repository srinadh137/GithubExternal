public class Generic
{
public static void main(String args[])
{
var o1=new G<>(10);
var o2=new G<>(8.12);
var o3=new G<>(12.1f);
var o4=new G<>("Charan");

o1.display();
o2.display();
o3.display();
o4.display();
}
}
class G<T>{
T obj;
G(T obj)
{
this.obj=obj;
}
public void display()
{
System.out.println("Parameter is "+obj);
}
}
