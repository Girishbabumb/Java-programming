class rectangle {
    int length, width;

    rectangle() {
        this(5,5);
    }
    rectangle(int l,int w){
        length = l;
        width = w;
    }

    void area() {
        System.out.println("Area:"+(length*width));
    }
}
public class Rectangle {
    public static void main(String[] args) {
        rectangle r = new rectangle();
    constructorr.area();
    }
}