package com.xxcm.game.manager.kafka.consumer;

import com.xxcm.game.manager.constant.LogTopic;
import com.xxcm.game.manager.kafka.service.KafkaConsumerService;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;


/**
 * @Author: caochaojie
 * @Date: 2025-11-0514:30
 */
@Component
@Slf4j
public class KafkaConsumerListener {

    @Autowired
    private KafkaConsumerService kafkaConsumerService;

    @KafkaListener(topics = LogTopic.GAME_USER_ACTION_LOG, groupId = "game-manager-user-action-group-01")
    public void consumerActionLog(ConsumerRecord<String, byte[]> record, Acknowledgment ack) {
        try {
            byte[] value = record.value();
            boolean ok = kafkaConsumerService.consumerActionLog(value);
            if (ok) {
                ack.acknowledge();
            }
        } catch (Exception e) {
            log.error(">>> kafkaHandler处理数据异常：", e);
        }
    }

    @KafkaListener(topics = LogTopic.STATICS_RECORD_TOPIC, groupId = "game-manager-statics-group_01")
    public void consumerStatistic(ConsumerRecord<String, byte[]> record, Acknowledgment ack) {
        try {
            byte[] value = record.value();
        } catch (Exception e) {
            log.error(">>> kafkaHandler处理数据异常：", e);
        }
    }
}
