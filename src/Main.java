import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //System.out.println("Задача 1");
        int[] intArr = new int[3];
        intArr[0] = 1;
        intArr[1] = 2;
        intArr[2] = 3;

        float[] floatArr = {1.57f, 7.654f, 9.986f};

        char[] charArr = {'a', 'b', 'c', 'd'};

        System.out.println("Задача 2");

        for (int i = 0; i < intArr.length; i++) {
            if (i == intArr.length - 1) {
                System.out.println(intArr[i]);
                break;
            }
            System.out.print(intArr[i] + ", ");
        }

        for (int i = 0; i < floatArr.length; i++) {
            if (i == floatArr.length - 1) {
                System.out.println(floatArr[i]);
                break;
            }
            System.out.print(floatArr[i] + ", ");
        }

        for (int i = 0; i < charArr.length; i++) {
            if (i == charArr.length - 1) {
                System.out.println(charArr[i]);
                break;
            }
            System.out.print(charArr[i] + ", ");
        }

        System.out.println(" ");
        System.out.println("Задача 3");
        for (int i = intArr.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(intArr[i]);
                break;
            }
            System.out.print(intArr[i] + ", ");
        }

        for (int i = floatArr.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(floatArr[i]);
                break;
            }
            System.out.print(floatArr[i] + ", ");
        }

        for (int i = charArr.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(charArr[i]);
                break;
            }
            System.out.print(charArr[i] + ", ");
        }

        System.out.println(" ");
        System.out.println("Задача 4");
        for (int i = 0; i < intArr.length; i++) {
            if (intArr[i] % 2 > 0) {
                intArr[i]++;
            }
        }
        System.out.println(Arrays.toString(intArr));
    }
}