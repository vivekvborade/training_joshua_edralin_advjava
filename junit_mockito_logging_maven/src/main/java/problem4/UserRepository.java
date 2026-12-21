package problem4;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);
}