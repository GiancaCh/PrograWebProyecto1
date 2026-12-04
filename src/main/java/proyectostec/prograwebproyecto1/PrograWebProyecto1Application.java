package proyectostec.prograwebproyecto1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class PrograWebProyecto1Application implements WebMvcConfigurer {

    public static void main(String[] args) {
        SpringApplication.run(PrograWebProyecto1Application.class, args);
    }
    @Override
    public void addViewControllers(ViewControllerRegistry registry){
        registry.addViewController("/").setViewName("paginalogin");
    }
}
