package com.spring.task1.DependencyStudy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dependency {

   public String model="polo" ;
    public Engine engine;
    @Autowired
    public  Dependency(Engine engine){
        this.engine=engine;
    }

    public void run(){
        System.out.println(model +" is running with " + engine.enginee +" engine");
    }

}
