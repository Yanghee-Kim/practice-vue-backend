package com.practice.backendVue.common.config;

import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.aop.Advisor;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.interceptor.NameMatchTransactionAttributeSource;
import org.springframework.transaction.interceptor.RollbackRuleAttribute;
import org.springframework.transaction.interceptor.RuleBasedTransactionAttribute;
import org.springframework.transaction.interceptor.TransactionAttribute;
import org.springframework.transaction.interceptor.TransactionInterceptor;

/**
 * 
 * AopConfig
 *
 * @author  김양희
 * @since   2026. 2. 10.
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 * 수정일         수정자        수정내용
 * ----------   --------    ---------------------------
 * 2026. 2. 10.   김양희       최초 생성
 *
 * </pre>
 */
@Slf4j
@Aspect
@Component
public class AopConfig {

	/**
	 * controller 호출 전
	 * @param joinPoint
	 * @return
	 * @throws Throwable
	 */
	@Around("execution(* com.practice.backendVue..*Controller.*(..))")
	public Object beforeController(ProceedingJoinPoint joinPoint) throws Throwable {
		MDC.put("trace.id", UUID.randomUUID().toString().replace("-", ""));
		return joinPoint.proceed();
	}

	/**
	 * controller 호출 후
	 * @param joinPoint
	 * @param returnValue
	 */
	@AfterReturning(pointcut = "execution(* com.practice.backendVue..*Controller.*(..))", returning = "returnValue")
	public void afterController(JoinPoint joinPoint, Object returnValue) {
		MDC.clear();
	}

	/**
	 * controller, service 시작 전후 로그
	 * @param pjp
	 * @return
	 * @throws Throwable
	 */
    @Around(
      "execution(* com.practice.backendVue..*Controller.*(..)) || " +
      "execution(* com.practice.backendVue..*Service.*(..))"
    )
    public Object logging(ProceedingJoinPoint pjp) throws Throwable {
    	
        // 시작 시간
        long start = System.currentTimeMillis();

        // 메소드 / 파라미터
        String method = pjp.getSignature().toShortString();
        Object[] args = pjp.getArgs();

        log.info("[ENTER] {} args={}", method, args);

        try {
            Object result = pjp.proceed();
            log.info("[EXIT ] {} ({}ms)", method, System.currentTimeMillis() - start);
            return result;
        } catch (Exception e) {
            log.error("[ERROR] {} ({}ms)", method, System.currentTimeMillis() - start, e);
            throw e;
        }
    }
    
    /**
     * 트랜젝션 처리
     * @param transactionManager
     * @return
     */
    @Bean
    public Advisor txAdviceAdvisor(PlatformTransactionManager transactionManager) {

        // Service 전체에 적용 (빈 이름이 *Service 인 것들)
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression("bean(*Service)");

        // 조회(list*) 트랜잭션 속성 (readOnly)
        RuleBasedTransactionAttribute readOnlyTx = new RuleBasedTransactionAttribute();
        readOnlyTx.setReadOnly(true);
        readOnlyTx.setRollbackRules(
                Collections.singletonList(new RollbackRuleAttribute(Exception.class))
        );

        // 쓰기(add*/update*/delete*) 트랜잭션 속성
        RuleBasedTransactionAttribute writeTx = new RuleBasedTransactionAttribute();
        writeTx.setRollbackRules(
                Collections.singletonList(new RollbackRuleAttribute(Exception.class))
        );

        // 메소드명 prefix 매핑
        Map<String, TransactionAttribute> nameMap = new HashMap<>();
        nameMap.put("list*", readOnlyTx);
        nameMap.put("add*", writeTx);
        nameMap.put("update*", writeTx);
        nameMap.put("delete*", writeTx);

        NameMatchTransactionAttributeSource tas = new NameMatchTransactionAttributeSource();
        tas.setNameMap(nameMap);

        // TransactionInterceptor 생성
        TransactionInterceptor ti = new TransactionInterceptor();
        ti.setTransactionManager(transactionManager);
        ti.setTransactionAttributeSource(tas);

        return new DefaultPointcutAdvisor(pointcut, ti);
    }
}
