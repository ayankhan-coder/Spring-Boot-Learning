package in.coderArmy.Practice.beanlifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component("MyCustomBean")
public class CartService implements BeanNameAware, ApplicationContextAware/*, InitializingBean*/ /*, DisposableBean*/  {

    private User user;

    public CartService(User user) {
        System.out.println("Cart Service Constructor Called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Aware inter face called");
        System.out.println("Bean name is : "+ name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Aware Interface Called ");
        System.out.println("Application Context is : "+ applicationContext);
    }

    @PostConstruct
    public void start(){
        System.out.println("Initilaizaiton Method Called using Post Construct annotation");
    }


    //    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Initialization Callback method called using InitalizingBean Interface");
//    }

//    public void start(){
//        System.out.println("Initialization Callback Called using Custom init method");
//    }

    public void addToCart(){
        System.out.println("Added To Cart");
    }


    //    @PreDestroy
//    public void stop(){
//        System.out.println("Bean Destroyed Using PreDestroy Annotation");
//    }

//    @Override
//    public void destroy() throws Exception {
//        System.out.println("Bean Destroyed Using Disposable Bean Interface");
//    }


//    public void stop(){
//        System.out.println("Bean Destroyed Using Custom Destroy Method");
//    }







}
