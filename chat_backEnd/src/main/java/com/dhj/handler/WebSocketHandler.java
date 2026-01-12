package com.dhj.handler;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
@ServerEndpoint("/chat")
public class WebSocketHandler {
    //存储所有在线客户端(线程安全的Map):key=会话ID,value=会话对象
    private static final Map<String, Session> ONLINE_CLIENTS = new ConcurrentHashMap<>();
    //时间格式化器
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    //连接成功
    @OnOpen
    public void onopen(Session session) {
        ONLINE_CLIENTS.put(session.getId(), session);
        log.info("客户端连接成功{},当前在线人数{}", session.getId(), ONLINE_CLIENTS.size());
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        //解析客户端发送的json数据
        JSONObject msgJson = JSON.parseObject(message);
        String msgId = msgJson.getString("msgId");
        String sender = msgJson.getString("sender");
        String content = msgJson.getString("content");
        //构建聊天消息响应(添加时间,未读状态)
        JSONObject chatMsg = new JSONObject();
        chatMsg.put("msgId", msgId);
        chatMsg.put("sender", sender);
        chatMsg.put("content", content);
        chatMsg.put("time", LocalTime.now().format(TIME_FORMATTER));
        //广播聊天消息给所有客户端
        broadcastMessage(chatMsg.toJSONString());
        log.info("转发聊天消息,sender={},content={}", sender, content);
    }

    @OnError
    public void onError(Session session, Throwable error) {
        log.error("客户端连接错误:{}", session.getId(), error);
        //把发生错误的踢出
        ONLINE_CLIENTS.remove(session.getId());
    }

    //连接关闭
    @OnClose
    public void onClose(Session session) {
        log.info("客户端断开连接{},当前在线人数{}", session.getId(), ONLINE_CLIENTS.size());
        ONLINE_CLIENTS.remove(session.getId());
    }

    //广播消息
    private void broadcastMessage(String msg) {
        ONLINE_CLIENTS.forEach(((sessionId, session) -> {
            if (session.isOpen()) {
                try {
                    session.getBasicRemote().sendText(msg);
                } catch (IOException e) {
                    log.error("广播消息失败:sessionId={}", sessionId, e);
                }
            }
        }));
    }


}













