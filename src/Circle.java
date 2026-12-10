public class Circle extends Shape{


    private double radius;

    public Circle(){

    }

    public Circle(double radius){
        this.radius = radius;
    }


    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if(radius <= 0){
            System.out.println("Invalid number.");
            this.radius = 0.0; // to rewrite it from the main class
        }else{
            this.radius = radius;
        }

    }


    @Override
    public double calculateArea() {

        return ( 3.14 * (radius * radius) );
    }

    @Override
    public double calculateCircumfere() {

        return( 2 * (3.14 * radius) );
    }
}
