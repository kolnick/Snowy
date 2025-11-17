package com.xxcm.game.manager.kafka.service;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.xxcm.game.manager.biz.log.PlayerLogHandler;
import com.xxcm.game.manager.codec.LogCodec;
import com.xxcm.game.manager.kafka.log.base.PlayerLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author: caochaojie
 * @Date: 2025-11-1718:42
 */

@Service
@Slf4j
public class KafkaConsumerService {

    private final Map<Class<?>, PlayerLogHandler<?>> handlerMap = new HashMap<>();

    @Autowired
    public KafkaConsumerService(List<PlayerLogHandler<?>> handlers) {
        for (PlayerLogHandler<?> handler : handlers) {
            // 获取实现类的 Class 对象
            Class<?> handlerClass = handler.getClass();

            // 获取实现接口的泛型参数 PlayerLogHandler<T> 中的 T 类型
            Class<?> genericType = resolveGenericType(handlerClass, PlayerLogHandler.class, 0);
            if (genericType != null) {
                handlerMap.put(genericType, handler);
            } else {
                log.warn("无法解析 {} 的泛型类型", handlerClass.getName());
            }
        }
    }

    /**
     * 解析指定类实现的指定接口的第 index 个泛型类型
     *
     * @param clazz      实现类
     * @param genericIfc 目标接口，比如 PlayerLogHandler.class
     * @param index      泛型参数索引，一般是 0
     * @return 泛型类型 Class，解析失败返回 null
     */
    private static Class<?> resolveGenericType(Class<?> clazz, Class<?> genericIfc, int index) {
        // 遍历实现的接口，寻找 genericIfc
        Type[] interfaces = clazz.getGenericInterfaces();
        for (Type type : interfaces) {
            if (type instanceof ParameterizedType pt) {
                if (pt.getRawType() instanceof Class<?> rawType
                        && rawType.equals(genericIfc)) {
                    Type arg = pt.getActualTypeArguments()[index];
                    if (arg instanceof Class<?> c) {
                        return c;
                    } else if (arg instanceof ParameterizedType p) {
                        // 泛型参数本身还是泛型，取原始类型
                        if (p.getRawType() instanceof Class<?> rc) {
                            return rc;
                        }
                    }
                }
            }
        }

        // 如果没在当前类找到，尝试递归查找父类
        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null && !superClass.equals(Object.class)) {
            return resolveGenericType(superClass, genericIfc, index);
        }

        return null;
    }

    public boolean consumerActionLog(byte[] message) {
        PlayerLog playerLog = LogCodec.decoder(message);
        PlayerLogHandler handler = handlerMap.get(playerLog.getClass());
        handler.handle(playerLog);
        return true;
    }

    private static final Map<Class<?>, Object> MAPPER_CACHE = new ConcurrentHashMap<>();

    public <T> int insertByEntity(T entity) {
        Class<?> entityClass = entity.getClass();
        Object mapperBean = MAPPER_CACHE.computeIfAbsent(entityClass, cls -> {
            try {
                String mapperName = cls.getPackage().getName().replace("entity", "mapper")
                        + "." + cls.getSimpleName() + "Mapper";
                return SpringUtil.getBean(Class.forName(mapperName));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        return ReflectUtil.invoke(mapperBean, "insert", entity);
    }

}
