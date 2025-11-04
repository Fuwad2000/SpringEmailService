package ca.sheridancollege.oladega.security;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

import lombok.AllArgsConstructor;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {

	private UserDetailsServiceImpl userDetailsService;
	
	private AccessDeniedHandler accessDenied;
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		return encoder;
	}
	@Bean
	public AuthenticationManager authManager(HttpSecurity http,
			PasswordEncoder passwordEncoder) throws Exception 
	{
		AuthenticationManagerBuilder authenticationManagerBuilder =
				http.getSharedObject(AuthenticationManagerBuilder.class);
		
		authenticationManagerBuilder.userDetailsService(userDetailsService)
		.passwordEncoder(passwordEncoder);
		return authenticationManagerBuilder.build();
	}
	

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http.csrf().disable();
		http.headers().frameOptions().disable();
		
		http.authorizeHttpRequests((authz)->authz
				.requestMatchers(antMatcher("/")).permitAll()
				.requestMatchers(antMatcher("/Polices")).permitAll()
				.requestMatchers(antMatcher("/Polices/**")).permitAll()
				.requestMatchers(antMatcher("/home/registrationPage")).permitAll()
				.requestMatchers(antMatcher("/register")).permitAll()
				.requestMatchers(antMatcher("/home/addPage")).hasAnyRole("BOSS")
				.requestMatchers(antMatcher("/home/addPageSubmit")).hasAnyRole("BOSS")
				.requestMatchers(antMatcher("/home/viewPage")).permitAll()
				.requestMatchers(antMatcher("/home/emailPage")).hasAnyRole("BOSS","GUEST")
				.requestMatchers(antMatcher("/home/editPageSubmit")).hasAnyRole("BOSS","GUEST")
				.requestMatchers(antMatcher("/edit/**")).hasAnyRole("BOSS")
				.requestMatchers(antMatcher("/edit")).hasRole("BOSS")
				.requestMatchers(antMatcher("/delete/**")).hasAnyRole("BOSS")
				.requestMatchers(antMatcher("/img/**")).permitAll()
				.requestMatchers(antMatcher("/h2-console/**")).permitAll()
				.anyRequest().authenticated()
				)
		.formLogin((formLogin)->formLogin
				.loginPage("/login")
				.failureUrl("/login?failed")
				.permitAll()
				)
		.logout((logout)->logout
				.deleteCookies("remove")
				.invalidateHttpSession(true)
				.logoutUrl("/logout")
				.logoutSuccessUrl("/?logout")
				.permitAll()
				)
		.exceptionHandling((ex)->
		ex.accessDeniedHandler(accessDenied)
		);
		
		return  http.build();
				
	}
}
