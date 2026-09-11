package come.projects.MyProject3.Controllers;


import come.projects.MyProject3.Entity.LoginEntity;
import come.projects.MyProject3.Services.LoginPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:63342")
public class LoginPageController {

    @Autowired
    private LoginPage loginPage;

    @PostMapping("/register")
    public LoginEntity register(@RequestBody LoginEntity loginEntity) {
        return loginPage.register(loginEntity);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginEntity loginEntity) {
        boolean success = loginPage.login(
                loginEntity.getUsername(),
                loginEntity.getPassword()
        );
        if (success) {
            return "Login Successful";
        }
        return "Invalid";
    }
}
