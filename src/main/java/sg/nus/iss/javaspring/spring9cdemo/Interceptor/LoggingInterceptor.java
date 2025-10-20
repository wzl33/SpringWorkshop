package sg.nus.iss.javaspring.spring9cdemo.Interceptor;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Enumeration;
@Component
public class LoggingInterceptor  implements HandlerInterceptor {
    private static final Logger log =  LoggerFactory.getLogger(LoggingInterceptor.class);
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
        log.info("preHandle");
        log.info("RequestURL:{}",request.getRequestURL().toString());
        Enumeration<String> ParameterNames = request.getParameterNames();
        while(ParameterNames.hasMoreElements()){
            String ParameterName = ParameterNames.nextElement();
            String ParameterValue = request.getParameter(ParameterName);
            log.info("ParameterName:{},ParameterValue:{}",ParameterName,ParameterValue);
        }
        return true;
    }
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView){
        log.info("postHandle");
    }
    public void afterCompletion(HttpServletRequest request,HttpServletResponse response, Object handler,Exception ex){
        log.info("afterCompletion");
    }
}
