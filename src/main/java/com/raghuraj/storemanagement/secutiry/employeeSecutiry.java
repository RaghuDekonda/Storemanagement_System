package com.raghuraj.storemanagement.secutiry;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class employeeSecutiry {

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests((authz) -> authz
                                                .requestMatchers("/", "/*.html", "/*.css", "/*.js", "/favicon.ico")
                                                .permitAll()
                                                .requestMatchers(HttpMethod.POST, "/employees/**").hasRole("MANAGER")
                                                .requestMatchers(HttpMethod.GET, "/employees/read/**")
                                                .hasAnyRole("PRODUCT-MANAGER", "MANAGER")
                                                .requestMatchers(HttpMethod.POST, "/product/desk/**")
                                                .hasAnyRole("CASHIER", "MANAGER", "PRODUCT-MANAGER")
                                                .requestMatchers(HttpMethod.POST, "/product/**")
                                                .hasAnyRole("MANAGER", "PRODUCT-MANAGER")
                                                .requestMatchers(HttpMethod.GET, "/product/desk/**")
                                                .hasAnyRole("CASHIER", "MANAGER", "PRODUCT-MANAGER")
                                                .anyRequest().authenticated())
                                .httpBasic(basic -> basic.authenticationEntryPoint(
                                                (request, response, exception) -> response.setStatus(401)));
                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return PasswordEncoderFactories.createDelegatingPasswordEncoder();
        }

        @Bean
        public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
                UserDetails Manager = User.builder()
                                .username("StoreManager")
                                .password(passwordEncoder.encode("Manager@123"))
                                .roles("MANAGER")
                                .build();

                UserDetails ProductManager = User.builder()
                                .username("ProductManager")
                                .password(passwordEncoder.encode("PManager@123"))
                                .roles("PRODUCT-MANAGER")
                                .build();

                UserDetails Raghuraj = User.builder()
                                .username("Raghuraj")
                                .password(passwordEncoder.encode("R@ghu0123"))
                                .roles("MANAGER")
                                .build();

                UserDetails Cashier = User.builder()
                                .username("Cashier")
                                .password(passwordEncoder.encode("RaghurajStore"))
                                .roles("CASHIER")
                                .build();

                return new InMemoryUserDetailsManager(Manager, ProductManager, Raghuraj, Cashier);
        }

}
