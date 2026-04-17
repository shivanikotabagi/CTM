package com.taskmanager.controller;

import com.taskmanager.dto.NotificationDTO;
import com.taskmanager.security.CustomUserDetailsService;
import com.taskmanager.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<List<NotificationDTO.NotificationResponse>> getNotifications(
            @AuthenticationPrincipal CustomUserDetailsService.CustomUserDetails principal,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(
                notificationService.getUserNotifications(principal.getId(), page, size));
    }

    @GetMapping("/unread-count")
    public ResponseEntity<NotificationDTO.UnreadCountResponse> getUnreadCount(
            @AuthenticationPrincipal CustomUserDetailsService.CustomUserDetails principal) {
        NotificationDTO.UnreadCountResponse response = new NotificationDTO.UnreadCountResponse();
        response.setCount(notificationService.getUnreadCount(principal.getId()));
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetailsService.CustomUserDetails principal) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead(
            @AuthenticationPrincipal CustomUserDetailsService.CustomUserDetails principal) {
        notificationService.markAllAsRead(principal.getId());
        return ResponseEntity.ok().build();
    }
}
