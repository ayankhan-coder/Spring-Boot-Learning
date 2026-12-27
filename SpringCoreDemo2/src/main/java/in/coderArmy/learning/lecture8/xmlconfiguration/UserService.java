package in.coderArmy.learning.lecture8.xmlconfiguration;

import java.util.List;

public class UserService {

    private List<String> users;

    public UserService(List<String> users) {
        this.users = users;
    }

    public List<String> getUsers() {
        return users;
    }
}
