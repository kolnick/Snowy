package com.xxcm.game.manager.kafka.config;

import cn.hutool.core.collection.CollUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.xxcm.game.manager.constant.LogTopic;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.KafkaFuture;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @Author: caochaojie
 * @Date: 2025-03-2820:21
 */
@Configuration
@Slf4j
public class KafkaTopicInitializer {

    @Value("${kafka.topic.auto-create}")
    private boolean autoCreateTopic;
    @Value("${kafka.topic.partitions}")
    private int numPartitions;
    @Value("${kafka.topic.replicas}")
    private short replicationFactor;
    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @PostConstruct
    public void init() {
        if (autoCreateTopic) {
            // 获取
            Map<String, Object> map = Maps.newHashMap();
            map.put("bootstrap.servers", bootstrapServers);
            AdminClient adminClient = AdminClient.create(map);
            KafkaFuture<Set<String>> names = adminClient.listTopics().names();
            try {
                List<String> checkTopics = Lists.newArrayList(LogTopic.GAME_USER_ACTION_LOG, LogTopic.STATICS_RECORD_TOPIC);
                Set<String> topicNames = names.get();
                List<NewTopic> newTopics = Lists.newArrayList();
                for (String checkTopic : checkTopics) {
                    if (topicNames.contains(checkTopic)) {
                        continue;
                    }
                    newTopics.add(new NewTopic(checkTopic, numPartitions, replicationFactor));
                }
                if (CollUtil.isEmpty(newTopics)) {
                    return;
                }
                // 创建 topic
                adminClient.createTopics(newTopics);
            } catch (Exception e) {
                log.error("KafkaTopicInitializer init error", e);
            } finally {
                adminClient.close();
            }
        }
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, byte[]> manualAckContainerFactory(
            ConsumerFactory<String, byte[]> consumerFactory) {
        ConcurrentKafkaListenerContainerFactory<String, byte[]> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);
        return factory;
    }

}
