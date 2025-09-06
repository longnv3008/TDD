package Stub;

public class UserService {
    private IUserRepository userRepository;
    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void AddUser(User user) {
        if(this.userRepository.getAll().stream().filter(u->u.getUsername().equals(user.getUsername())).findFirst().isPresent()) {
            throw new RuntimeException("User with name " + user.getUsername() + " already exists");
        }
        else
        {
            this.userRepository.addUser(user);
        }
    }
}
