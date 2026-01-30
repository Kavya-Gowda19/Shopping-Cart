
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class EncodePwd {
    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("admin123"));
    }
}
//$2a$10$U0qvq4SashQ2i98DAYQBD./Og4/pdDoeSKq/u5U0JYT0NI.582Yiq