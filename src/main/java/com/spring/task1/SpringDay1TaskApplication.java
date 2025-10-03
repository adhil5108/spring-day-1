package com.spring.task1;

import com.spring.task1.DependencyStudy.Dependency;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDay1TaskApplication {

    public static void main(String[] args) {
      ApplicationContext context =  SpringApplication.run(SpringDay1TaskApplication.class, args);
       Dependency dep= context.getBean(Dependency.class);
        dep.run();
    }

}
