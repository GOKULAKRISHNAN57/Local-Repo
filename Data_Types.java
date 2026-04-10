package Java_Fundamentals;

public class Data_Types {

    public static void main(String[] args) {

        byte aByte1 = 127; // range from -129 to 127
                           // byte range is 256
        int number1 = aByte1;

        int number2 = 12;
        byte aByte2 = (byte) number2;

        int number3 = 257;
        byte aByte3 = (byte) number3;// number3 is divided by byte range
                                     // 257/256

        System.out.println("number1 = "+number1);
        System.out.println("aByte3 = "+aByte3);


        //Casting is Explicit Conversion

        float floatNumber1 = 5.6f;
        int floatToInt = (int) floatNumber1;

        System.out.println("floatToInt = "+floatToInt);

        if(true)
            System.out.println();

    }

}
