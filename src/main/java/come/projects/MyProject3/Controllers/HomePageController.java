package come.projects.MyProject3.Controllers;

import come.projects.MyProject3.Services.HomePage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomePageController {

    @Autowired
    private HomePage homePage;

    @GetMapping("")
    public String home() {
        return homePage.Welcome();
    }


}
