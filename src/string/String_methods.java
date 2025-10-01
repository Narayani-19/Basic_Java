package string;

public class String_methods {
    public static void main(String[] args) {
        String name = "Narayani Kundu";
        System.out.println(name);
        int value = name.length();
        System.out.println(value);
        String lstring = name.toLowerCase(); //convert to lower case
        System.out.println(lstring);
        String ustring = name.toUpperCase();  // convert to upper case
        System.out.println(ustring);
        String nontrimmmed = "      naru  ";
        System.out.println(nontrimmmed);
        String trimmed = nontrimmmed.trim();//trims the extra spaces
        System.out.println(trimmed);

        System.out.println(name.substring(3));//starts from the specified index and prints till the last
        System.out.println(name.substring(3,8));//start index included but end index not included
        System.out.println(name.replace('N','R')); //replaces new character with new character
        System.out.println(name.replace("ani","shi"));
        System.out.println(name.startsWith("Na")); //checks starts with specified or not
        System.out.println(name.startsWith("Ta"));
        System.out.println(name.endsWith("ki"));  //checks end with ki or not
        System.out.println(name.charAt(7)); //gives index at index 7 //if match not found returns -1
        System.out.println(name.indexOf("ya"));
        System.out.println(name.indexOf("a")); //gives index of first occurrence
        System.out.println(name.indexOf("a",2)); //searches for the string from the specified index
        System.out.println(name.lastIndexOf("a"));
        System.out.println(name.equals("Narayani"));
        System.out.println(name.equalsIgnoreCase("narayani KUNDU")); //ignores the case
        System.out.println("Printing double quote\" ");



    }
}
