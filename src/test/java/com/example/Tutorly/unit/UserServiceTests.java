package com.example.Tutorly.unit;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.ActiveProfiles;

import com.example.Tutorly.domain.User;
import com.example.Tutorly.exception.UserAlreadyExistsException;
import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.core.UserService;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class UserServiceTests {
    @Mock
    private IUserRepository userRepository;


    @InjectMocks
    private UserService userService;

    @Test
    public void verifyUserNotExists_validRequest_NothingReturn() {
        String username = "johndoe@gmail.com";

        when(userRepository.findByEmail(username)).thenReturn(null);

        assertDoesNotThrow(() -> userService.verifyUserNotExists(username));
    }

    @Test
    public void verifyUserNotExists_invalidRequest_ThrowUserAlreadyExistsException() {
        String username = "johndoe@gmail.com";

        User mockUser = mock(User.class);

        when(userRepository.findByEmail(username)).thenReturn(mockUser);
        assertThrows(UserAlreadyExistsException.class, () -> userService.verifyUserNotExists(username));
    }

    @Test
    public void loadUserByUsername_validRequest_ReturnUser() {
        String username = "johndoe@gmail.com";

        User mockUser = mock(User.class);

        when(userRepository.findByEmail(username)).thenReturn(mockUser);

        UserDetails user = userService.loadUserByUsername(username);

        assertEquals(mockUser, user);
    }

    @Test
    public void loadUserByUsername_invalidRequest_ThrowUserNotFoundExceptionException() {
        String username = "johndoe@gmail.com";

        when(userRepository.findByEmail(username)).thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.loadUserByUsername(username));
    }

}
