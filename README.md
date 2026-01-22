# 💬 Real-Time Chat Application (Spring Boot + WebSocket)

A **full-screen, real-time chat application** built using **Spring Boot WebSocket (STOMP)** and a **premium frontend UI**.  
Supports **left/right chat bubbles**, **live messaging**, and a **modern professional design**.

---

## 🚀 Features

- 🔴 Real-time messaging using WebSocket
- ↔️ Left & Right chat bubbles (sender-based)
- ✅ Blue tick for sent messages
- 🎨 Premium full-screen UI
- 📱 Responsive design
- ⚡ Fast & lightweight

---

## 📸 Screenshots

### 🔹 Full Screen Chat View
![Fulliamge Chat](screenshots/fulliamge.png)

### 🔹 Left Side Messages (Other Users)
![Left Message](screenshots/left.png)

### 🔹 Right Side Messages (Your Messages)
![Right Message](screenshots/right.png)

---

## 🛠️ Tech Stack

### Backend
- Java
- Spring Boot
- Spring WebSocket
- STOMP Protocol

### Frontend
- HTML5
- CSS3
- Bootstrap 5
- JavaScript
- SockJS + STOMP.js

---

## 📁 Project Structure

```text
chat-app/
├── src/main/java/
│   ├── config/
│   │   └── WebSocketConfig.java
│   ├── controller/
│   │   └── ChatController.java
│   └── model/
│       └── ChatMessage.java
│
├── src/main/resources/
│   └── templates/
│       └── chat.html
│
├── screenshots/
│   ├── full-screen.png
│   └── left-right-messages.png
│
├── pom.xml
└── README.md







▶️ How to Run the Project
1️⃣ Clone the repository
git clone https://github.com/your-username/chat-app.git

2️⃣ Run Spring Boot application
mvn spring-boot:run

3️⃣ Open in browser
http://localhost:8080


Open in two browser tabs to test real-time messaging.
