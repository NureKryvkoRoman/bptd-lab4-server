package ua.nure.kryvko.dh;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {
    Logger logger = LoggerFactory.getLogger(WebSocketEventListener.class);
    private final ChatUserRegistry userRegistry;
    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public WebSocketEventListener(ChatUserRegistry userRegistry, SimpMessagingTemplate messagingTemplate) {
        this.userRegistry = userRegistry;
        this.messagingTemplate = messagingTemplate;
    }

    @EventListener
    public void handleConnect(SessionConnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();
        logger.info("Connected: {}", sessionId);
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();

        if (sessionId == null) return;

        System.out.println("Disconnected: " + sessionId);

        userRegistry.removeUser(sessionId);

        messagingTemplate.convertAndSend(
                "/topic/publicKeys",
                userRegistry.getAllPublicKeys()
        );
    }
}
