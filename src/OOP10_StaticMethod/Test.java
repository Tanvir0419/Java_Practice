package OOP10_StaticMethod;

public class Test
{
    static void main()
    {
        Demo obj1 = new Demo();
        obj1.display1();
        //For static method don't need to create object [class.method]
        Demo.display2();
    }
}
