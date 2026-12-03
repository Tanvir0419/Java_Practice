package OOP17_VariableLengthArgument;
public class AddDemo
{
    void add(int... num)// can receive argument of any length
    {
        int sum = 0;
        for (int x : num)//enhanced for loop(Will run until the last argument)
        {
            sum += x;
        }

        System.out.println(sum);
    }
}
