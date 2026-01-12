<template>
  <div class="chat-container">
    <h2 class="chat-title">Vue3 + WebSocket 双人聊天</h2>
    <!-- 消息列表 -->
    <div class="message-list">
      <div
          v-for="(msg, index) in messageList"
          :key="index"
          :class="['message-item', msg.sender === nickname ? 'self' : 'other']"
      >
        <!-- 昵称 -->
        <div class="msg-sender">{{ msg.sender }}</div>
        <!-- 消息内容 -->
        <div class="msg-content">{{ msg.content }}</div>
        <!-- 时间 -->
        <div class="msg-time">{{ msg.time }}</div>
      </div>
    </div>
    <!-- 输入框区域 -->
    <div class="input-area">
      <input
          v-model="inputMsg"
          placeholder="请输入消息..."
          class="msg-input"
          @keyup.enter="sendMessage"
      />
      <button @click="sendMessage" class="send-btn">发送</button>
    </div>
  </div>
</template>

<script setup>
import {ref, onMounted, onUnmounted} from 'vue';

// 响应式数据
const nickname = ref('用户' + Math.floor(Math.random() * 1000)); // 随机昵称
const inputMsg = ref('');
const messageList = ref([]);
let ws = null;

// 初始化 WebSocket 连接
onMounted(() => {
  // 连接服务端 WebSocket
  ws = new WebSocket('ws://localhost:8080/chat');

  // 连接成功回调
  ws.onopen = () => {
    console.log('已连接到聊天服务器');
  };

  // 接收服务端消息
  ws.onmessage = (e) => {
    const msg = JSON.parse(e.data);
    messageList.value.push(msg); // 添加到消息列表
    // 自动滚动到最新消息
    setTimeout(() => {
      const messageListEl = document.querySelector('.message-list');
      messageListEl.scrollTop = messageListEl.scrollHeight;
    }, 0);
  };

  // 连接关闭回调
  ws.onclose = () => {
    console.log('与服务器断开连接');
  };
});

// 发送消息
const sendMessage = () => {
  if (!inputMsg.value.trim() || !ws) return;
  // 发送消息到服务端
  ws.send(JSON.stringify({
    sender: nickname.value,
    content: inputMsg.value.trim()
  }));
  // 清空输入框
  inputMsg.value = '';
};

// 页面卸载时关闭连接
onUnmounted(() => {
  if (ws) ws.close();
});
</script>

<style scoped>
/* 整体容器 */
.chat-container {
  width: 600px;
  margin: 30px auto;
  border: 1px solid #e8e8e8;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  background-color: #fff;
}

/* 聊天标题 */
.chat-title {
  text-align: center;
  color: #333;
  margin: 0 0 20px 0;
  font-size: 20px;
  font-weight: 600;
}

/* 消息列表 */
.message-list {
  height: 500px;
  overflow-y: auto;
  border-bottom: 1px solid #f0f0f0;
  margin-bottom: 20px;
  padding: 10px;
}

/* 滚动条美化 */
.message-list::-webkit-scrollbar {
  width: 6px;
}

.message-list::-webkit-scrollbar-thumb {
  background-color: #ddd;
  border-radius: 3px;
}

/* 消息项通用样式 */
.message-item {
  max-width: 70%;
  margin-bottom: 15px;
  display: flex;
  flex-direction: column;
}

/* 对方消息（左对齐） */
.other {
  align-items: flex-start;
}

/* 自己的消息（右对齐） */
.self {
  align-items: flex-end;
}

/* 昵称样式 */
.msg-sender {
  font-size: 12px;
  color: #666;
  margin-bottom: 4px;
  padding: 0 8px;
}

/* 消息内容样式 */
.msg-content {
  padding: 10px 14px;
  border-radius: 8px;
  line-height: 1.4;
  word-break: break-all;
}

/* 对方消息内容 */
.other .msg-content {
  background-color: #f5f5f5;
  color: #333;
  border-top-left-radius: 0;
}

/* 自己消息内容 */
.self .msg-content {
  background-color: #1677ff;
  color: #fff;
  border-top-right-radius: 0;
}

/* 时间样式 */
.msg-time {
  font-size: 10px;
  color: #999;
  margin-top: 4px;
  padding: 0 8px;
}

/* 输入区域 */
.input-area {
  display: flex;
  gap: 10px;
  align-items: center;
}

/* 输入框 */
.msg-input {
  flex: 1;
  padding: 12px 15px;
  border: 1px solid #e8e8e8;
  border-radius: 20px;
  outline: none;
  font-size: 14px;
  transition: border-color 0.2s;
}

.msg-input:focus {
  border-color: #1677ff;
}

/* 发送按钮 */
.send-btn {
  padding: 12px 25px;
  background-color: #1677ff;
  color: #fff;
  border: none;
  border-radius: 20px;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.2s;
}

.send-btn:hover {
  background-color: #0958d9;
}

.send-btn:disabled {
  background-color: #8cb8ff;
  cursor: not-allowed;
}
</style>