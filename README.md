# Chat Demo - WebSocket 双人聊天室

基于 Vue3 + Spring Boot + WebSocket 的实时双人聊天应用

## 项目简介

这是一个简单但功能完整的实时聊天应用，支持多人在线聊天。前端使用 Vue3 + Vite 构建，后端使用 Spring Boot + WebSocket 实现实时消息推送。

## 技术栈

### 前端
- **Vue 3.5.26** - 渐进式 JavaScript 框架
- **Vite 7.3.0** - 下一代前端构建工具
- **WebSocket** - 实时双向通信

### 后端
- **Spring Boot 2.6.13** - Java 应用框架
- **WebSocket** - 实时通信协议
- **Fastjson2 2.0.60** - JSON 处理库
- **Lombok** - 简化 Java 代码
- **Maven** - 项目构建工具

## 项目结构

```
chat_demo/
├── chat-demo/              # 前端项目
│   ├── public/            # 静态资源
│   ├── src/
│   │   ├── App.vue        # 主应用组件
│   │   └── main.js        # 入口文件
│   ├── package.json       # 前端依赖配置
│   └── vite.config.js     # Vite 配置
└── chat_backEnd/          # 后端项目
    ├── src/main/
    │   ├── java/com/dhj/
    │   │   ├── Application.java           # 启动类
    │   │   ├── config/
    │   │   │   └── WebSocketConfig.java   # WebSocket 配置
    │   │   └── handler/
    │   │       └── WebSocketHandler.java  # WebSocket 消息处理
    │   └── resources/
    │       └── application.properties     # 应用配置
    └── pom.xml             # Maven 依赖配置
```

## 功能特性

- 实时消息推送
- 多人在线聊天
- 消息广播
- 在线用户管理
- 美观的聊天界面
- 自动滚动到最新消息

## 快速开始

### 环境要求

- Node.js: ^20.19.0 || >=22.12.0
- Java: 1.8+
- Maven: 3.6+

### 后端启动

1. 进入后端目录
```bash
cd chat_backEnd
```

2. 使用 Maven 启动项目
```bash
mvn spring-boot:run
```

或者先打包再运行
```bash
mvn clean package
java -jar target/chat_backEnd-0.0.1-SNAPSHOT.jar
```

3. 后端服务将在 `http://localhost:8080` 启动

### 前端启动

1. 进入前端目录
```bash
cd chat-demo
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run dev
```

4. 前端服务将在 `http://localhost:5173` 启动（具体端口以终端输出为准）

### 使用说明

1. 确保后端服务已启动
2. 启动前端服务
3. 在浏览器中打开前端地址
4. 可以在多个浏览器窗口或标签页中打开，模拟多个用户聊天
5. 输入消息并点击发送或按回车键发送消息

## 核心功能说明

### WebSocket 连接

前端通过 WebSocket 连接到后端：
```javascript
ws = new WebSocket('ws://localhost:8080/chat');
```

### 消息格式

**发送消息格式：**
```json
{
  "sender": "用户昵称",
  "content": "消息内容"
}
```

**接收消息格式：**
```json
{
  "msgId": "消息ID",
  "sender": "发送者昵称",
  "content": "消息内容",
  "time": "发送时间 HH:mm:ss"
}
```

### 后端消息处理

- `@OnOpen`: 客户端连接时触发，将会话存储到在线用户列表
- `@OnMessage`: 接收到消息时触发，广播消息给所有在线用户
- `@OnClose`: 客户端断开连接时触发，从在线用户列表中移除
- `@OnError`: 发生错误时触发，移除出错的会话

## 配置说明

### 后端配置 (application.properties)
```properties
server.port=8080
```

### 前端配置 (vite.config.js)
默认配置，无需修改。如需修改后端地址，请修改 `src/App.vue` 中的 WebSocket 连接地址。

## 开发命令

### 前端
```bash
npm run dev      # 启动开发服务器
npm run build    # 构建生产版本
npm run preview  # 预览生产构建
```

### 后端
```bash
mvn clean compile      # 编译项目
mvn clean package      # 打包项目
mvn spring-boot:run    # 运行项目
mvn test              # 运行测试
```

## 注意事项

1. 确保后端服务先于前端启动
2. WebSocket 连接地址需与后端配置一致
3. 多用户聊天时，建议在不同浏览器或隐私模式下打开多个窗口
4. 消息广播给所有在线用户，包括发送者自己

## 许可证

MIT License

## 作者

dhj

<img width="1165" height="1228" alt="image-20260112185835494" src="https://github.com/user-attachments/assets/94413814-eb1d-438e-9504-20d5c70b1001" />

