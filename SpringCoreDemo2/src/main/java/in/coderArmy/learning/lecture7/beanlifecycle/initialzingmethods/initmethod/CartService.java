package in.coderArmy.learning.lecture7.beanlifecycle.initialzingmethods.initmethod;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
//@Component
public class CartService /*implements InitializingBean*/ {

    Map<Integer,String> map;

    public CartService() {
        map = new HashMap<>();
        System.out.println("CartService Constructor Called");
    }

    public void start(){
        System.out.println("Call Back Method Called");
        map.put(1,"Aditya");
        map.put(2,"Ayan");
        map.put(3,"Martha");
        System.out.println("Values Inserted");

    }

    public void getValue(int value){
        System.out.println(map.get(value));
    }




//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Call Back Method Called");
//        map.put(1,"Aditya");
//        map.put(2,"Ayan");
//        map.put(3,"Martha");
//        System.out.println("Values Inserted");
//    }
}
