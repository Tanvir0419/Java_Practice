package OOP24_SuperMethod;
public class Sub extends Super
{
    @Override
    void display()
    {
        super.display();
        System.out.println("Inside sub class");
    }
}
