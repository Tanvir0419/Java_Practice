package OOP12_VariableHiding;
public class Box
{
    double height, width, depth;

    //solving way of instance variable hiding (when local and instance variable both named same)
    Box(double height, double width, double depth)
    {
        this.height = height;
        this.width = width;
        this.depth = depth;
    }

    void displayVol()
    {
        double volume = height * width * depth;
        System.out.println("Volume= " + volume);
    }
}
