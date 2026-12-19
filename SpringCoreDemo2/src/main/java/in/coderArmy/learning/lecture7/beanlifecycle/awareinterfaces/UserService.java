package in.coderArmy.learning.lecture7.beanlifecycle.awareinterfaces;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;
//Aware interface: Spring gives your bean information about the Spring environment.
@Component("userBean")
public class UserService implements BeanNameAware, ApplicationContextAware {

    @Override    //An Aware interface is a callback interface. That means Spring automatically calls its method at the appropriate point in the bean lifecycle.
    public void setBeanName(String name) {// it tells the bean its registered name inside Spring.
        System.out.println("Bean Name is : "+ name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException { // Purpose: It gives the bean access to the ApplicationContext that manages it.
        System.out.println("Application Context Name is : "+ applicationContext);
    }
}
