package Stub;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UserServiceTest {
    @Test
    public void should_show_exception_after_add_user_existed()
    {
        IUserRepository userRepository = new UserRepositoryStub();
        UserService userService = new UserService(userRepository);
        User user = new User();
        user.setUsername("Test");
        user.setPassword("test");
        Exception ex = assertThrows(RuntimeException.class, ()->userService.AddUser(user));

        assertThat(ex.getMessage(),equalTo("User with name " + user.getUsername() + " already exists"));
    }

    @Test
    public void usingMock()
    {
        User user = new User();
        user.setUsername("Test");
        user.setPassword("test");
        List<User> users = new ArrayList<User>();
        users.add(user);

        //Mock
        IUserRepository userRepository = mock(UserRepository.class);
        when(userRepository.getAll()).thenReturn(users);

        UserService userService = new UserService(userRepository);
        Exception ex = assertThrows(RuntimeException.class, ()->userService.AddUser(user));

        assertThat(ex.getMessage(),equalTo("User with name " + user.getUsername() + " already exists"));
    }
}
