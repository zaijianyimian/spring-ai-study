package com.example.mingtops.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatHistoryRepository {
    /**
     * 保存会话记录
     * @param type
     * @param chatId
     */
    void save(String type,String chatId);
    /**
     * 获取会话记录
     * @param type
     */
    List<String> getChatIds(String type);
}
