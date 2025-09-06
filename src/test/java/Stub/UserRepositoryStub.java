package Stub;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryStub implements IUserRepository {
    @Override
    public List<User> getAll() {
        List<User> users = new ArrayList<>();
        User user = new User();
        user.setUsername("Test");
        user.setPassword("test");
        users.add(user);
        return users;
    }

    @Override
    public void addUser(User user) {

    }
}
