package sg.nus.iss.javaspring.spring9cdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import sg.nus.iss.javaspring.spring9cdemo.Interceptor.LoggingInterceptor;

@Component
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    LoggingInterceptor loggingInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loggingInterceptor);
    }
}
