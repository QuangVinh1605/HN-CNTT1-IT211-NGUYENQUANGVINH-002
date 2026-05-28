package re.edu.hackathon.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* re.edu.hackathon.service.GamingGearsService.create(..)) || " +
            "execution(* re.edu.hackathon.service.GamingGearsService.update(..)) || " +
            "execution(* re.edu.hackathon.service.GamingGearsService.patch(..))")
    public void logMethodName(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AOP LOG] Method called: " + methodName);
    }
}