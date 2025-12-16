package ua.nure.kryvko.dh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {
    private final ChatUserRegistry userRegistry;
    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public MessageController(ChatUserRegistry userRegistry, SimpMessagingTemplate messagingTemplate) {
        this.userRegistry = userRegistry;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/registerKey")
    @SendToUser("/queue/session")
    public String registerKey(@Header("simpSessionId") String sessionId,
                              @Payload String publicKey) {

        userRegistry.addUser(sessionId, publicKey);
        messagingTemplate.convertAndSend("/topic/publicKeys",
                userRegistry.getAllPublicKeys());

        return sessionId;
    }

    @MessageMapping("/sendMessage")
    public void sendMessage(@Payload ChatMessageRequest request) {

        String senderId = request.senderId();

        // Ensure sender exists in registry
        if (userRegistry.getPublicKey(senderId) == null) {
            System.err.println("Unknown sender: " + senderId);
            return;
        }

        for (RecipientEncryptedMessage rem : request.recipients()) {

            String recipientId = rem.recipientId();

            // Log and skip unregistered recipients
            if (userRegistry.getPublicKey(recipientId) == null) {
                System.err.println("Unknown recipient: " + recipientId);
                continue;
            }

            ForwardedMessage outbound = new ForwardedMessage(
                    senderId,
                    rem.senderEphemeralKey(),
                    rem.nonce(),
                    rem.ciphertext()
            );

            SimpMessageHeaderAccessor headers = SimpMessageHeaderAccessor.create();
            headers.setSessionId(recipientId);
            headers.setLeaveMutable(true);

            messagingTemplate.convertAndSend(
                    "/queue/messages",
                    outbound,
                    headers.getMessageHeaders()
            );
        }
    }
}
