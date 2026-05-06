package com.pluralsight;

public class NameFormatter {
    private NameFormatter() {
    }

    public static String format(String firstName, String lastName) {
        return lastName+", "+firstName;
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix){
        return lastName+", "+prefix+". "+firstName+" "+middleName+", "+suffix;
    }

    /***
     *You should assume that an incoming fullName will always come formatted in this
     * order:
     * Prefix FirstName MiddleName LastName, Suffix
     * @return String->LastName, Prefix FirstName MiddleName, Suffix
     */
    public static String format(String fullName){
       String[] spiltFullName = fullName.split(" ");
        switch (spiltFullName.length){
            case 5 -> {
                String prefix = spiltFullName[0];
                String firstName = spiltFullName[1];
                String middleName = spiltFullName[2];
                String lastName = spiltFullName[3];
                String suffix = spiltFullName[4];
                return lastName+", "+prefix+" "+firstName+" "+middleName+", "+suffix;
            }
            case 4 -> {
                String firstName = spiltFullName[0];
                String middleName = spiltFullName[1];
                String lastName = spiltFullName[2];
                String suffix = spiltFullName[3];
                return lastName+", "+firstName+" "+middleName+", "+suffix;
            }
            case 3 ->{
                String firstName = spiltFullName[0];
                String lastName = spiltFullName[1];
                String middleName = spiltFullName[2];
                return lastName+" "+firstName+" "+middleName;
            }
            case 2->{
                String firstName= spiltFullName[0];
                String lastName = spiltFullName[1];
                return lastName +" "+firstName;
            }
        }
        return null;
    }

}
