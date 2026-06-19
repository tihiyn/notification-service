package com.example.notificationservice.dao;

import com.example.notificationservice.dao.model.ManagerChat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface ManagerChatRepository extends JpaRepository<ManagerChat, String> {
    List<ManagerChat> findAllByUsernameIn(Set<String> usernames);
}
