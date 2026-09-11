package come.projects.MyProject3.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "login")
@Data
public class LoginEntity {

    @Id
    public String id;

    public String username;

    public String password;

    public LoginEntity() {
    }

    public LoginEntity(String username, String password) {
        this.username = username;
        this.password = password;
    }

}
