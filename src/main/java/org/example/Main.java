package org.example;

import org.example.Controllers.StudentController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        var context=new AnnotationConfigApplicationContext(AppConfig.class);

        var beanRepoCustomized=context.getBean(org.example.Repositories.StudentRepository.class);
//        var beanController=context.getBean(org.example.Controllers.StudentController.class);
//        var beanService=context.getBean(org.example.Services.StudentService.class);

//        System.out.println(beanRepo);
//        System.out.println(beanController);
//        System.out.println(beanService);
        System.out.println(beanRepoCustomized);

    }
}
