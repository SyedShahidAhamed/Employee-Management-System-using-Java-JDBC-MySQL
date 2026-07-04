package loginaccess;

public class Login {
    private static String USERNAME = "user123";
    private static  String PASSWORD ="admin@123";

    public static String getUSERNAME() {
        return USERNAME;
    }

    public static void setUSERNAME(String USERNAME) {
        Login.USERNAME = USERNAME;
    }

    public static String getPASSWORD() {
        return PASSWORD;
    }

    public static void setPASSWORD(String PASSWORD) {
        Login.PASSWORD = PASSWORD;
    }
    public static  boolean loginAccess(String username,String password)
    {
        return USERNAME.equalsIgnoreCase(username) && PASSWORD.equalsIgnoreCase(password);
    }

}
