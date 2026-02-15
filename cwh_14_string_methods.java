public class cwh_14_string_methods {
    public static void main(String[] args) {
         String name = "suhel";
        // int value  = name.length();
        // System.out.println(value);

        // String Lstring = name.toLowerCase();
        // System.out.println(Lstring);

        // String ustring = name.toUpperCase();
        // System.out.println(ustring);


        // String noonTrimmedString = "     suhel   ";
        // System.out.println(noonTrimmedString);

        // String trimmedString = noonTrimmedString.trim();
        // System.out.println(trimmedString);
        System.out.println(name.substring(3));

        System.out.println(name.replace('s', 'r'));
        System.out.println(name.replace("s",  "soo" ));
        System.out.println(name.startsWith("su"));
        System.out.println(name.endsWith("l"));
    


    }
}
