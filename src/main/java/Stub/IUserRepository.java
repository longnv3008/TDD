package Stub;

import java.util.List;

public interface IUserRepository {
    List<User> getAll();
    void addUser(User user);
}
