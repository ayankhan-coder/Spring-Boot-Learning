package in.coderArmy.learning.lecture8.xmlconfiguration;

import java.util.List;

public class UserService {

//    private List<String> users;
//
//    public UserService(List<String> users) {
//        this.users = users;
//    }
//
//    public List<String> getUsers() {
//        return users;
//    }


    public UserService() {
        System.out.println("UserService Constructor");
    }

    public void init(){
        System.out.println("Post Construct Method Called");
    }

    public void cleanUp(){
        System.out.println("Pre Destroy Method Called");
    }
}
