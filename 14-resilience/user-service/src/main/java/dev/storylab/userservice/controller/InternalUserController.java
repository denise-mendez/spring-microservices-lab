package dev.storylab.userservice.controller;

import dev.storylab.userservice.dto.NotificationContactResponse;
import dev.storylab.userservice.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("internal/users")
public class InternalUserController {
    private final UserService userService;

    public InternalUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/accounts/{accountId}/notification-contact")
    public NotificationContactResponse getNotificationContact(@PathVariable Long accountId) {
        return userService.getNotificationContact(accountId);
    }
}
