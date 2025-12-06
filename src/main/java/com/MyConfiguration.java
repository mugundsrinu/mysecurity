package com;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class MyConfiguration extends WebSecurityConfigurerAdapter {
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		// TODO Auto-generated method stub
		auth.inMemoryAuthentication().withUser("muthu")
				.password("$2a$12$TNhWLdmE/EroLUeo61tTtulJapZ46BGH0S0DMEep5DCC5B9zWYtou").roles("manager");
		auth.inMemoryAuthentication().withUser("surya")
				.password("$2a$12$ShtUofi1GY9y2RwGYJhvKu811nlSzkNO66HAZPuQj0dw26.H5/Rzq").roles("trainer");
		auth.inMemoryAuthentication().withUser("mugund")
				.password("$2a$12$ABOj2Tm0JMq/qQ2a3jEvze8pahE6WYABf9.qaR7NJzWBZFivRbxH6").roles("student");

		// muthu=$2a$12$TNhWLdmE/EroLUeo61tTtulJapZ46BGH0S0DMEep5DCC5B9zWYtou muthu@123
		// surya=$2a$12$ShtUofi1GY9y2RwGYJhvKu811nlSzkNO66HAZPuQj0dw26.H5/Rzq surya@123
		// mugund=$2a$12$ABOj2Tm0JMq/qQ2a3jEvze8pahE6WYABf9.qaR7NJzWBZFivRbxH6 mugu@123
	}

	@Bean
	public PasswordEncoder getPassword() {
		// return NoOpPasswordEncoder.getInstance();
		return new BCryptPasswordEncoder(12);

	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests().antMatchers("/student").permitAll().and().formLogin();
		http.authorizeRequests().antMatchers("/trainer").hasAnyRole("manager", "trainer");
		http.authorizeRequests().antMatchers("/*").hasRole("manager");

	}
}
