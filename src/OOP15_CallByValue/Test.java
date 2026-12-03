package OOP15_CallByValue;
public class Test
{
    static void main()
    {
        CallByValue obj = new CallByValue();
        int x = 10;
        System.out.println("x before call: " + x);

        obj.change(x);
        System.out.println("x after call: " + x);
        //no change will happen to x(actual parameter) as it is called by value. value of i(formal parameter) will be changed
    }
}
