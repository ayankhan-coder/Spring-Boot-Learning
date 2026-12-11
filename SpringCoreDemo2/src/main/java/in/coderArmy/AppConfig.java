package in.coderArmy;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration     // defines configuration class
@ComponentScan("in.coderArmy") // scans for the classes who are annotated with @component
public class AppConfig {

}
