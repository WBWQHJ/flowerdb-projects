package com.wbw.config;
//
//import com.wbw.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig extends WebSecurityConfigurerAdapter {
//
//    @Autowired
//    private UserService userService;
//
//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        http.authorizeRequests()
//                // 前台功能允许匿名访问（使用英文双引号，无多余空格）
//                .antMatchers("/", "/product/**", "/cart/**", "/user/register", "/user/login").permitAll()
//                // 后台功能仅管理员可访问
//                .antMatchers("/admin/**").hasRole("ADMIN")
//                // 其他请求需登录
//                .anyRequest().authenticated()
//                .and()
//                .formLogin()
//                .loginPage("/user/login")
//                .defaultSuccessUrl("/index")
//                .failureUrl("/user/login?error")
//                .permitAll()
//                .and()
//                .logout()
//                .logoutUrl("/user/logout")
//                .logoutSuccessUrl("/index")
//                .permitAll()
//                .and()
//                .csrf().disable();  // 若不使用 CSRF token，请禁用（常见于传统表单提交）
//    }
//
////    @Override
////    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
////        auth.userDetailsService(userService)
////                .passwordEncoder(new BCryptPasswordEncoder());
////    }
//}