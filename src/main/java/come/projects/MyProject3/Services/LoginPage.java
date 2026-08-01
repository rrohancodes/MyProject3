package come.projects.MyProject3.Services;

import come.projects.MyProject3.Entity.LoginEntity;
import come.projects.MyProject3.Repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginPage {

    @Autowired
    private LoginRepository loginRepository;

    public LoginEntity register(LoginEntity loginEntity) {
        return loginRepository.save(loginEntity);
    }

    public boolean login(String username, String password) {
        Optional<LoginEntity> loginEntity = loginRepository.findByUsername(username);
        if (loginEntity.isPresent()) {
            return (loginEntity.get().getPassword().equals(password));
        }
        return false;
    }
}
