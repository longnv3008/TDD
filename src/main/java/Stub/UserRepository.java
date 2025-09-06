package Stub;

import java.util.List;

public class UserRepository implements IUserRepository {
    @Override
    public List<User> getAll() {
        return List.of();
    }

    @Override
    public void addUser(User user) {

    }
}
