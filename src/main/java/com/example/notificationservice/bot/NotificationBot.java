package com.example.notificationservice.bot;

import com.example.notificationservice.dao.ManagerChatRepository;
import com.example.notificationservice.dto.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationBot {
    private final TelegramClient telegramClient;
    private final ManagerChatRepository repository;

    public void sendNotification(Notification n) {
        repository.findAllByUsernameIn(n.getManagers())
            .forEach(chat -> {
                SendMessage message = SendMessage
                    .builder()
                    .chatId(chat.getChatId())
                    .text("🔔 В Вашем предприятии %s появилась новая поездка для авто с номером %s.\nПункт отправления: %s.\nПункт назначения: %s.".formatted(n.getEnterprise(), n.getRegNum(), n.getStart(), n.getFinish()))
                    .build();
                try {
                    telegramClient.execute(message);
                } catch (TelegramApiException e) {
                    log.error("Не удалось отправить уведомление в чат {}", chat.getChatId(), e);
                }
            });
    }
}
