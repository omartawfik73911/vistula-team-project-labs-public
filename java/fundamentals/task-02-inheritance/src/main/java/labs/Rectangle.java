package labs;
public class Rectangle extends Shape {

    private final double width;

    private final double height;
    public recatngle(double width, double height){
        super("recatngle");
        this.width = width;
        this.height = height;

    }

    public double are() {
        return width * height;

    }

}
