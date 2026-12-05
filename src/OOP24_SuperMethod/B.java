package OOP24_SuperMethod;
public class B extends A
{
    @Override
    void display()
    {
        super.display();
        System.out.println("Inside sub class");
    }
}
