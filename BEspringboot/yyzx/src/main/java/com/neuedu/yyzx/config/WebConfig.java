package com.neuedu.yyzx.config;

import com.neuedu.yyzx.interceptor.CheckTokenInterceptor;
import com.neuedu.yyzx.utils.DateConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

/**
 * @author: wudagai
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Resource
    private CheckTokenInterceptor checkTokenInterceptor;

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new DateConverter());
    }
    
    /**
     * 静态资源映射
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射图片资源
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:images/");
    }
    
    /**
     * 拦截器校验Token
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //定义排除swagger访问的路径、登录接口
        String[] swaggerExcludes = new String[]{"/swagger-ui.html","/doc.html", "/swagger-resources/**", "/webjars/**", "/login/**"};
        registry.addInterceptor(checkTokenInterceptor)
                .addPathPatterns("/**") //拦截所有的 url
                .excludePathPatterns("/user/login")//排除url: /user/login (登录)
                .excludePathPatterns("/swagger-resources/**", "/webjars/**", "/v2/**", "/swagger-ui.html/**","/doc.html/**","/")
                .excludePathPatterns("/images/**"); // 排除图片资源
    }


}