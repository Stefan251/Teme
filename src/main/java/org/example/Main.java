package org.example;

public class Tema0410 {

    static void main(String[] args) {
        // exercitiul 1
        int year = 1900;

        if (year >= 1900 && year <= 2016) {
            boolean isLeapYear;

            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                isLeapYear = true;
            } else {
                isLeapYear = false;
            }

            if (isLeapYear) {
                System.out.println(year + " is leap year");
            } else {
                System.out.println(year + " is not leap year");
            }

        } else {
            System.out.println("Year must be between 1990 and 2016");
        }

        //Shapes
        drawShapeCorners(4, 4);
        drawFullShape(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        drawShapeOutline(4, 4);


        //Odd Number
        int num = 7;
        if (isOddNumber(num)) {
            System.out.println(num + " este impar.");
        } else {
            System.out.println(num + " este par.");
        }
    }

    // exercitiul 2
    static void drawFullShape(int width, int height) {

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print("*");
            }
            System.out.print("\r\n");
        }
    }

    //exercitiul 3
    static void drawShapeOutline(int width, int height) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0) {
                    System.out.print("*");
                } else if (i == height - 1) {
                    System.out.print("*");
                } else if (j == 0) {
                    System.out.print("*");
                } else if (j == width - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // exercitiul 4
    static void drawShapeCorners(int width, int height) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 && j == 0) {
                    System.out.print("*");
                } else if (i == 0 && j == width - 1) {
                    System.out.print("*");
                } else if (i == height - 1 && j == 0) {
                    System.out.print("*");
                } else if (i == height - 1 && j == width - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }


    //exercitiul 5
    public static boolean isOddNumber(int n) {
        return n % 2 != 0;
    }
}
