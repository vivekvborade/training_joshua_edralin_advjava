package problem4;

public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public String getUserName(int id) {
        return repo.findById(id)
                .map(User::name)
                .orElseThrow(() -> new IllegalArgumentException("No user " + id));
    }
}