package come.projects.MyProject3.Services;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class HomePage {

    public String Welcome() {
        return "Hello Coder!!";
    }
}
