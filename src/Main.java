public class Main {
    public static void main(String[] args) {

        // Wrapper classes = Allow primitive values (int, char, double, boolean)
        //                     to be used as objects. "Wrap them in an object"
        //                     Generally, don't wrap primitives unless you need an object.
        //                      Allows use of Collection Framework and static utility Methods.

/*
        //BOXING
        //int a = 123; same as below:
        Integer a = new Integer(123);
        Double b = new Double(3.14);
        Character c = new Character('$');
        Boolean d = new Boolean(true);
        //Autoboxing:
        //Modern way:
        Integer a = 123;
        Double b = 3.14;
        Character c = '$';
        Boolean d = true;

        String e = "Pizza";
/*these ARE ALL REFERENCE DATA TYPES THEY ARE PART OF OBJECT*/
/*
        //UNBOXING
        // we are taking a primitive that wrapped in an object and unboxing
        int x = a;
        double x = b;
        char x =  c;
/*
        //Wrapping
        //converting Integer into a string using the integer wrapper class,
        //it's access statically so we type the name of the class, integer called the two string method
        //which is static and then pass it in integer like 123
*/
        /*
        String a = Integer.toString(123);
        String b = Double.toString(3.14);
        String c = Character.toString('@');
        String d = Boolean.toString(false);

        //Strings concatenating together
        String x = a + b + c + d;

        System.out.println(x);
        //1233.14@false
*/
        /*
        //Another useful utility method of wrapper classes "PARSING"
        int a = Integer.parseInt("123");
        double b = Double.parseDouble("3.14");
        char c = "Pizza".charAt(0);
        boolean d = Boolean.parseBoolean("true");

        String x = a + b + c + d;
        System.out.println(x);

       // this is not going to work because I am mixing different datatypes
        */

        char letter = 'A';
        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isUpperCase(letter));

    }
}




/*This training is fromm the Bro code
 https://www.youtube.com/watch?v=5bt07czziV4&list=PLZPZq0r_RZOOj_NOZYq_R2PECIMglLemc&index=55

 */