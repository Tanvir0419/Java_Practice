package StaticMethod;

public class Test
{
    static void main()
    {
        Demo obj1 = new Demo();
        obj1.display1();

        Demo.display2();//for static method dont need to create object
    }
}
