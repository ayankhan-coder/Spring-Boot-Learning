package in.coderArmy.learning.lecture7.beanlifecycle.destructioncallbacks;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
@Component
public class CartService /*implements DisposableBean*/ {

    Map<Integer,String> map;

    public CartService() {
        map = new HashMap<>();
        System.out.println("CartService Constructor Called");
    }

    @PostConstruct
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

    @PreDestroy
    public void stop(){
        map.clear();
        System.out.println("Bean Destroyed");
    }

//    @Override
//    public void destroy() throws Exception {
//        map.clear();
//        System.out.println("Bean Destroyed");
//    }

//    public void stop(){
//        map.clear();
//        System.out.println("Bean Destroyed");
//    }
}
