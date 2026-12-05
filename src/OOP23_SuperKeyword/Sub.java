package OOP23_SuperKeyword;
public class Sub extends Super
{
    int x = 5;
    void display()
    {
        System.out.println(super.x);//use super to point that x will show the value of x in super class(Call of instance keyword)
    }
}
