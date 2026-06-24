package com.qrkj.aop;

import java.lang.reflect.Method;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.qrkj.anotation.LogNote;


/**
 * 日志类
 * @author hwq
 */
@Aspect
@Component
public class SystemLogAspect {
	private Logger logger=Logger.getLogger(SystemLogAspect.class);
    @Pointcut("execution (* com.qrkj.controll..*.*(..))")  
    public  void controllerAspect() {
    	logger.info("=====controllerAspect=====");
    }
    
    /**
     * 1、获得Target的类名输出
     * 2、获得签名的方法名输出
     * 3、获得切点所有参数输出
     * 4、反射加载Target类
     * 5、获得所有方法，遍历，找到签名的方法名
     * 6、输出方法的自定义标签
     * 
     */
    /**
     * 写操作日志
     * @param joinPoint
     * @throws ClassNotFoundException
     * @author hwq
     */
    @AfterReturning("controllerAspect()")
    public void afterReturn(JoinPoint joinPoint) throws ClassNotFoundException{
		logger.info("=====执行controller后置返回通知=====");
		logger.info("afterReturn " + joinPoint);
		String targetName = joinPoint.getTarget().getClass().getName();
		logger.info("===> Target ==" + targetName);
		String methodName = joinPoint.getSignature().getName();
		logger.info("===> methodName ==" + methodName);
		Object[] arguments = joinPoint.getArgs();
		String params = "";
		for (Object ar : arguments) {
			params += ar.toString() + ";";
			logger.info("=====通知参数=====" + ar.toString());
		}
		Class targetClass = null;
		try {
			targetClass = Class.forName(targetName);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Method[] methods = targetClass.getMethods();
		String operationType = "";
		String operationName = "";
		for (Method method : methods) {
			if (method.getName().equals(methodName)) {
				operationType = method.getAnnotation(LogNote.class).operationType();
				operationName = method.getAnnotation(LogNote.class).operationName();
				logger.info("operationType==>" + operationType);
				logger.info("operationName==>" + operationName);
				break;

			}
		}
		logger.info("=====controller后置通知开始=====");
		logger.info("请求方法:"
				+ (joinPoint.getTarget().getClass().getName() + ".===》"
						+ joinPoint.getSignature().getName() + "()") + "====》."
				+ operationType);
		logger.info("=====controller后置通知结束=====");
   }

    /**
     * 异常增强
     * @param joinPoint
     * @param e
     * @author hwq
     */
    @AfterThrowing(throwing="e",pointcut="execution(* com.qrkj.controll..*.*(..))")
    public void afterException(JoinPoint joinPoint,Throwable e){
    	 HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();  
         HttpSession session = request.getSession();  
         //读取session中的用户         
         //获取请求ip  
         String ip = request.getRemoteAddr();  
         String params = "";  
          if (joinPoint.getArgs() !=  null && joinPoint.getArgs().length > 0) {  
              for ( int i = 0; i < joinPoint.getArgs().length; i++) {  
             	 params+=joinPoint.getArgs()[i].toString()+";";
             }  
         }  
          try {   
             logger.error("=====异常通知开始=====");  
             logger.error("异常代码:" + e.getClass().getName()); 
             logger.error("异常信息:" + e.getMessage());  
             logger.error("异常方法:" + (joinPoint.getTarget().getClass().getName() + "." + joinPoint.getSignature().getName() + "()")); 
             logger.error("请求IP:" + ip);  
             logger.error("请求参数:" + params); 
             logger.error("=====异常通知结束=====");  
         }  catch (Exception ex) {  
             //记录本地异常日志  
             logger.error("==异常通知异常==");  
             logger.error("异常信息:"+ex.getMessage());  
         }  
          /*==========记录本地异常日志==========*/  
         logger.error("异常方法:{"+joinPoint.getTarget().getClass().getName() + joinPoint.getSignature().getName()+"}"
         			+"异常代码:{"+e.getClass().getName()+"}"
         			+"异常信息:{"+e.getMessage()+"}"
         			+"参数:{"+params+"}"); 
    }
  
}
