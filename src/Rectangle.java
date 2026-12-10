public class Rectangle extends Shape{

    private double height;
    private double width;


    public Rectangle(){

    }

    public Rectangle(double height, double width){
        this.height = height;
        this.width =  width;
    }


    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if(height <= 0){
            System.out.println("Invalid Number.");
            this.height = 0.0; // to rewrite it from the main class
        }else{
            this.height = height;
        }

    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if( width <= 0 ){
            System.out.println("Invalid Number.");
            this.width = 0.0; // to rewrite it from the main class
        }else{
           this.width = width;
        }

    }


    @Override
    public double calculateArea() {
        return ( height * width);
    }

    @Override
    public double calculateCircumfere() {
        return ( 2 * (height + width));
    }
}
