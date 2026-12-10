public class Triangle extends Shape {


    private double height;
    private double base;

    public Triangle(){

    }

    public Triangle(double height, double base){
        this.height = height;
        this.base =  base;

    }


    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if( height <=0){
            System.out.println("Invalid Number.");
            this.height = 0.0; // to rewrite it from the main class
        }else{
            this.height = height;
        }

    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if(base <= 0){
            System.out.println("Invalid Number.");
            this.base = 0.0; // to rewrite it from the main class
        }else{
            this.base = base;
        }

    }


    @Override
    public double calculateArea() {
        return ( (base * height )/2 );
    }

    @Override
    public double calculateCircumfere() {
        return (base * 3);
    }
}
