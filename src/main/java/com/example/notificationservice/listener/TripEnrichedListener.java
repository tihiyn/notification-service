package com.example.notificationservice.listener;

import com.example.notificationservice.bot.NotificationBot;
import com.example.notificationservice.config.KafkaConfig;
import com.example.notificationservice.dto.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class TripEnrichedListener {
    private final NotificationBot bot;

    @KafkaListener(topics = KafkaConfig.TRIP_CREATED_ENRICHED_TOPIC, groupId = "notification-service")
    public void onTripEnriched(Notification notification) {
        log.info("Получено обогащённое уведомление regNum={}", notification.getRegNum());
        bot.sendNotification(notification);
    }
}
