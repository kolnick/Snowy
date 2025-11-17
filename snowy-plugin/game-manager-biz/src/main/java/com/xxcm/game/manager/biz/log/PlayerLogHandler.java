package com.xxcm.game.manager.biz.log;

import com.xxcm.game.manager.kafka.log.base.PlayerLog;

/**
 * @Author: caochaojie
 * @Date: 2025-11-1418:45
 */
public interface PlayerLogHandler<T extends PlayerLog> {

    void handle(T log);
}
