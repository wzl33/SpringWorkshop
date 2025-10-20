package sg.nus.iss.javaspring.spring9cexercise.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import sg.nus.iss.javaspring.spring9cexercise.interceptor.WebInterceptor;

@Component
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    WebInterceptor webInterceptor;
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(webInterceptor).addPathPatterns("/account/edit","/account/delete","/product/list","/product/create");
    }
}
