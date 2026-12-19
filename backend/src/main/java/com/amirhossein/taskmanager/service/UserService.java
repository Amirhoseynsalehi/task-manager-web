package com.amirhossein.taskmanager.service;

import com.amirhossein.taskmanager.dto.CurrentUserResponse;
import com.amirhossein.taskmanager.dto.UpdateUserPreferencesRequest;
import com.amirhossein.taskmanager.exception.InvalidTimeZoneException;
import com.amirhossein.taskmanager.model.User;
import com.amirhossein.taskmanager.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.util.Locale;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public CurrentUserResponse getCurrentUser(String email) {
        User user = getUserByEmail(email);
        return toResponse(user);
    }

    @Transactional
    public CurrentUserResponse updatePreferences(
            String email,
            UpdateUserPreferencesRequest request
    ) {
        String language = request.language().toLowerCase(Locale.ROOT);
        String timeZone = request.timeZone().trim();

        try {
            timeZone = ZoneId.of(timeZone).getId();
        } catch (DateTimeException exception) {
            throw new InvalidTimeZoneException();
        }

        User user = getUserByEmail(email);
        user.updatePreferences(language, timeZone);
        return toResponse(user);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Authenticated user was not found"));
    }

    private CurrentUserResponse toResponse(User user) {
        return new CurrentUserResponse(
                user.getEmail(),
                user.getPreferredLanguage(),
                user.getTimeZone()
        );
    }
}
