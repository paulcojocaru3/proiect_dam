package telecom_suport.config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

// Sprint 4 - UserDetailsService
@Service
public class TelecomUserDetailsService
        implements UserDetailsService {

    private final Map<String, UserDetails> utilizatori =
            new HashMap<>();

    public TelecomUserDetailsService(
            PasswordEncoder passwordEncoder) {

        utilizatori.put("admin",
                new TelecomUserDetails(
                        "admin",
                        passwordEncoder.encode("admin123"),
                        "ADMINISTRATOR"));

        utilizatori.put("coordonator",
                new TelecomUserDetails(
                        "coordonator",
                        passwordEncoder.encode("coord123"),
                        "COORDONATOR"));

        utilizatori.put("operator",
                new TelecomUserDetails(
                        "operator",
                        passwordEncoder.encode("operator123"),
                        "OPERATOR"));

        utilizatori.put("responsabil",
                new TelecomUserDetails(
                        "responsabil",
                        passwordEncoder.encode("resp123"),
                        "ANGAJAT_RESPONSABIL"));
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        UserDetails utilizator = utilizatori.get(username);

        if (utilizator == null) {
            throw new UsernameNotFoundException(
                    "Utilizator inexistent: " + username);
        }

        return utilizator;
    }
}