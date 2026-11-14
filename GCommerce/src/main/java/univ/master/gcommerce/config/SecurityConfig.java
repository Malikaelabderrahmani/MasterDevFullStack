package univ.master.gcommerce.config;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import univ.master.gcommerce.services.UserService;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
public class SecurityConfig {

    final UserService userService;

    public SecurityConfig(UserService userService) {
        this.userService = userService;
    }


    @Bean //un objet qui va etre injecter automatiquement par spring
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();//l'avantage et qui est lent
    }

    @Bean
    public DaoAuthenticationProvider daoAutheticationProvider()
    {
        DaoAuthenticationProvider dap = new DaoAuthenticationProvider(userService);
        dap.setPasswordEncoder(passwordEncoder());
        return dap;
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth
                .requestMatchers("/ventes/produits/stats").hasRole("ADMIN")
                .requestMatchers("/ventes/produits/**", "/register/**").permitAll()//tu peux entrer sans authentification
                //spring blocque les requets postes par ce qu;il veut modifier quelque chose
                .requestMatchers("/ventes/categories/**").hasAnyRole("ADMIN", "USER")

        ).formLogin(withDefaults()).httpBasic(withDefaults());
        return http.build();
    }

    //401 : lorsque l'utilisateur n'est pas accder des le debut pour ce logger
    //403 : l'utilisateur est connecter mais n'a pas le droit d'accder
}
