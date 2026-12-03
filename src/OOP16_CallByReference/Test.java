package OOP16_CallByReference;
public class Test
{
    static void main()
    {
        CallByReference obj = new CallByReference();
        obj.x = 10;
        System.out.println("x before call: " + obj.x);

        obj.change(obj);
        System.out.println("x after call: " + obj.x);
    }
}
