package ticket.booking.utils;


import org.mindrot.jbcrypt.BCrypt;

public class UserServiceUtil {
    public static boolean checkPassword(String password, String hashPassword) {

        return BCrypt.checkpw(password, hashPassword);
    }
    
    public static String hashPassword(String PlainPassword) {
        
        return BCrypt.hashpw(PlainPassword, BCrypt.gensalt());
    }
}
