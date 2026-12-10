import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        int choose = 0;
        int userrChoose = 0;

        double radiusCircle1 =1.0;
        double heightRectangle1 = 1.0;
        double widthRectangle1 = 1.0;
        double heightTriangle1 = 1.0;
        double baseTriangle1 = 1.0;


        do{

            System.out.println("Please chose: \n1-Circle\n2-Rectangle\n3-Triangle\n4-Exit");
            choose = input.nextInt();
            if(choose != 4){
                switch (choose){
                    case 1:

                        try {
                            System.out.println("Please enter the radius for circle 1: ");
                            radiusCircle1 = input.nextDouble();
                        }catch (InputMismatchException e){
                            System.out.println(e.getMessage());
                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }

                        Circle circle1 = new Circle();
                        circle1.setRadius(radiusCircle1);
                        if(circle1.getRadius() == 0.0){
                            System.out.println("Please enter the radius for circle 1: ");
                            radiusCircle1 = input.nextDouble();
                            circle1.setRadius(radiusCircle1);
                        }

                        do{
                            System.out.println("Please Chose:\n1-Area of circle\n2-Circumference of circle\n3-Both Area and Circumference\n4-Exit");
                            userrChoose = input.nextInt();
                            if(userrChoose != 4){
                                switch (userrChoose){
                                    case 1:
                                        System.out.println("The radius for circle 1 is: "+circle1.getRadius());
                                        System.out.println("The Area of circle 1: "+circle1.calculateArea());
                                        break;

                                    case 2:
                                        System.out.println("The radius for circle 1 is: "+circle1.getRadius());
                                        System.out.println("The Circumference of circle 1: "+circle1.calculateCircumfere());
                                        break;

                                    case 3:
                                        System.out.println("The radius for circle 1 is: "+circle1.getRadius());
                                        System.out.println("The Area of circle 1: "+circle1.calculateArea());
                                        System.out.println("The Circumference of circle 1: "+circle1.calculateCircumfere());
                                        break;

                                    default:
                                        System.out.println("Invalid Number");
                                }
                            }

                        }while (userrChoose != 4);


                        System.out.println();
                        break;

                    case 2:

                        try {

                            System.out.println("Please enter the Height for Rectangle 1: ");
                            heightRectangle1 = input.nextDouble();
                            System.out.println("Please enter the width for Rectangle 1: ");
                            widthRectangle1 = input.nextDouble();

                        }catch (InputMismatchException e){
                            System.out.println(e.getMessage());
                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }

                        Rectangle rectangle1 = new Rectangle();
                        rectangle1.setHeight(heightRectangle1);
                        rectangle1.setWidth(widthRectangle1);

                        if(rectangle1.getWidth()== 0.0 || rectangle1.getHeight() == 0.0){
                            System.out.println("Please enter the Height for Rectangle 1: ");
                            heightRectangle1 = input.nextDouble();
                            System.out.println("Please enter the width for Rectangle 1: ");
                            widthRectangle1 = input.nextDouble();
                            rectangle1.setHeight(heightRectangle1);
                            rectangle1.setWidth(widthRectangle1);
                        }

                        do{

                            System.out.println("Please Chose:\n1-Area of Rectangle\n2-Perimeter of Rectangle\n3-Both Area and Perimeter\n4-Exit");
                            userrChoose = input.nextInt();
                            if(userrChoose != 4){
                                switch (userrChoose){
                                    case 1:
                                        System.out.println("The Height: "+rectangle1.getHeight()+" ,The width: "+rectangle1.getWidth());
                                        System.out.println("The Area of Rectangle 1: "+rectangle1.calculateArea());
                                        break;

                                    case 2:
                                        System.out.println("The Height: "+rectangle1.getHeight()+" ,The width: "+rectangle1.getWidth());
                                        System.out.println("The Perimeter of Rectangle 2: "+rectangle1.calculateCircumfere());
                                        break;

                                    case 3:
                                        System.out.println("The Height: "+rectangle1.getHeight()+" ,The width: "+rectangle1.getWidth());
                                        System.out.println("The Area of Rectangle 1: "+rectangle1.calculateArea());
                                        System.out.println("The Perimeter of Rectangle 2: "+rectangle1.calculateCircumfere());
                                        break;

                                    default:
                                        System.out.println("Invalid Number");
                                }
                            }

                        }while (userrChoose != 4);


                        System.out.println();
                        break;

                    case 3:

                        try {
                            System.out.println("Please enter the Height of Triangle 1: ");
                            heightTriangle1 = input.nextDouble();
                            System.out.println("Please enter the base of Triangle 1: ");
                            baseTriangle1 = input.nextDouble();
                        }catch (InputMismatchException e){
                            System.out.println(e.getMessage());
                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }

                        Triangle triangle1 = new Triangle();
                        triangle1.setBase(baseTriangle1);
                        triangle1.setHeight(heightTriangle1);

                        if(triangle1.getHeight()== 0.0 || triangle1.getBase() == 0.0){
                            System.out.println("Please enter the Height of Triangle 1: ");
                            heightTriangle1 = input.nextDouble();
                            System.out.println("Please enter the base of Triangle 1: ");
                            baseTriangle1 = input.nextDouble();
                            triangle1.setBase(baseTriangle1);
                            triangle1.setHeight(heightTriangle1);
                        }

                        do{

                            System.out.println("Please Chose:\n1-Area of Triangle\n2-Perimeter of Triangle\n3-Both Area and Perimeter\n4-Exit");
                            userrChoose = input.nextInt();
                            if(userrChoose != 4){
                                switch (userrChoose){
                                    case 1:
                                        System.out.println("The Height: "+triangle1.getHeight()+" ,The base: "+triangle1.getBase());
                                        System.out.println("The Area of Triangle 1: "+triangle1.calculateArea());
                                        break;

                                    case 2:
                                        System.out.println("The Height: "+triangle1.getHeight()+" ,The base: "+triangle1.getBase());
                                        System.out.println("The Perimeter of Triangle 1: "+triangle1.calculateCircumfere());
                                        break;

                                    case 3:
                                        System.out.println("The Height: "+triangle1.getHeight()+" ,The base: "+triangle1.getBase());
                                        System.out.println("The Area of Triangle 1: "+triangle1.calculateArea());
                                        System.out.println("The Perimeter of Triangle 1: "+triangle1.calculateCircumfere());
                                        break;

                                    default:
                                        System.out.println("Invalid Number");
                                }
                            }

                        }while (userrChoose != 4);

                        System.out.println();
                        break;

                    default:
                        System.out.println("Invalid Number.");
                }
            }

        }while (choose != 4);



        Circle circle2 = new Circle();
        circle2.setRadius(4);
        System.out.println("The radius for circle 2 is: "+circle2.getRadius());
        System.out.println("The Area of circle 2: "+circle2.calculateArea());
        System.out.println("The Circumference of circle 2: "+circle2.calculateCircumfere());
        System.out.println();

        Circle circle3 = new Circle();
        circle3.setRadius(10);
        System.out.println("The radius for circle 3 is: "+circle3.getRadius());
        System.out.println("The Area of circle 3: "+circle3.calculateArea());
        System.out.println("The Circumference of circle 3: "+circle3.calculateCircumfere());
        System.out.println();

        System.out.println("************************");
        System.out.println();



        Rectangle rectangle2 = new Rectangle(14,18);
        System.out.println("The Height: "+rectangle2.getHeight()+" ,The width: "+rectangle2.getWidth());
        System.out.println("The Area of Rectangle 2: "+rectangle2.calculateArea());
        System.out.println("The Perimeter of Rectangle 2: "+rectangle2.calculateCircumfere());
        System.out.println();

        Rectangle rectangle3 = new Rectangle();
        rectangle3.setWidth(6);
        rectangle3.setHeight(8);
        System.out.println("The Height: "+rectangle3.getHeight()+" ,The width: "+rectangle3.getWidth());
        System.out.println("The Area of Rectangle 3: "+rectangle3.calculateArea());
        System.out.println("The Perimeter of Rectangle 3: "+rectangle3.calculateCircumfere());
        System.out.println();


        System.out.println("************************");
        System.out.println();


        Triangle triangle2 = new Triangle();
        triangle2.setBase(8);
        triangle2.setHeight(16);
        System.out.println("The Height: "+triangle2.getHeight()+" ,The base: "+triangle2.getBase());
        System.out.println("The Area of Triangle 2: "+triangle2.calculateArea());
        System.out.println("The Perimeter of Triangle 2: "+triangle2.calculateCircumfere());
        System.out.println();

        Triangle triangle3 = new Triangle(10,6);
        System.out.println("The Height: "+triangle3.getHeight()+" ,The base: "+triangle3.getBase());
        System.out.println("The Area of Triangle 3: "+triangle3.calculateArea());
        System.out.println("The Perimeter of Triangle 3: "+triangle3.calculateCircumfere());
        System.out.println();




    }
}
