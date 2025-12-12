package ua.nure.kryvko.dh;

public record ForwardedMessage(
        String senderId,
        String senderEphemeralKey,
        String nonce,
        String ciphertext
) {
}
