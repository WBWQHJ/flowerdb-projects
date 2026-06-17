package com.wbw.config;

import com.wbw.interceptor.ResourceInterceptor;
import org.apache.ibatis.plugin.Interceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@ComponentScan("com.wbw.controller")
@Configuration
@EnableWebMvc
public class SpringMVCConfig  implements WebMvcConfigurer {


    @Bean
    public InternalResourceViewResolver getInternalResourceViewResolver(){
        InternalResourceViewResolver internalResourceViewResolver=new InternalResourceViewResolver();
        internalResourceViewResolver.setSuffix(".jsp");
        return internalResourceViewResolver;
    }


////    视图解析器
//    @Override
//    public void configureViewResolvers(ViewResolverRegistry registry){
//        registry.jsp("",".jsp");
//    }


    //在拦截器的类中注册自定义拦截器
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new ResourceInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/resources/**","/resources/**/**","/upload/","upload/**","upload/**/**");
    }

//    在这个例子中，addResourceHandler("/static/**")指定了静态资源的URL映射，addResourceLocations("classpath:/static/")
//    指定了静态资源的实际路径。当您修改了这些配置时，SpringMVC会自动重新加载这些配置，以便更新静态资源的映射关系。

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/admin/good/goods").addResourceLocations("classpath:/upload/**");
    }
    //    开启对静态资源的访问
    @Override
    public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
        configurer.enable();
    }

}