package OOP17_VariableLengthArgument;
public class Test
{
    static void main()
    {
        AddDemo obj = new AddDemo();
        obj.add(10, 20);
        obj.add(10, 20, 30);
        obj.add(10, 20, 30, 40);
    }
}
