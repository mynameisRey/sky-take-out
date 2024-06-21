package com.sky.aspect;

import com.sky.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Aspect
@Component
@Slf4j
public class CacheCleanAspect {

    @Autowired
    private RedisTemplate redisTemplate;

    // 指定切入点表达式，这里假设你想在执行DishService中任何返回类型为Result的方法后清理缓存
    //com/sky/controller/admin/DishController.java
    @After("execution( * com.sky.controller.admin.DishController.delete(..)) " +
            "|| execution(* com.sky.controller.admin.DishController.update(..)) " +
            "|| execution(* com.sky.controller.admin.DishController.status(..))")
    public void cleanCacheBasedOnMethod(JoinPoint joinPoint) {
        log.info("删除redis");
        //将所有的菜品缓存数据清理掉
        Set keys = redisTemplate.keys("dish_*");
        redisTemplate.delete(keys);
    }
}
