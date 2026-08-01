package come.projects.MyProject3.Repository;

import come.projects.MyProject3.Entity.LoginEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface LoginRepository extends MongoRepository<LoginEntity, String> {
    Optional<LoginEntity> findByUsername(String username);
}
