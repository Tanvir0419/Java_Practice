package OOP12_VariableHiding;
public class BoxVolume
{
    static void main()
    {
        Box Box1 = new Box(10, 10, 10);
        Box1.displayVol();
        Box Box2 = new Box(20, 30, 10);
        Box2.displayVol();
    }
}
