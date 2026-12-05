package OOP25_SuperConstructor;
public class B extends A
{
    B()
    {
        super();//if no parameter inside constructor,the compiler automatically inserts super()
        System.out.println("Sub's Constructor");
    }
}
