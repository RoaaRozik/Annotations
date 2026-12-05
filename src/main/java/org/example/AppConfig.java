package org.example;

import org.example.Repositories.StudentRepository;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
        ///////exclude with type regex//////////
//        basePackages = "org.example",
//        excludeFilters =@ComponentScan.Filter(
//                type = FilterType.REGEX,
//                pattern = ".*y"))

        ///////include with type regex//////////
        basePackages = "org.example",
        includeFilters =@ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = ".*y"
                ),
        useDefaultFilters = false
)
       ///////exclude with type assign//////////
//        basePackages = "org.example",
//        excludeFilters =@ComponentScan.Filter(
//                type = FilterType.ASSIGNABLE_TYPE,
//                classes = StudentRepository.class))


        /////include with type assign//////////
//        basePackages = "org.example",
//        includeFilters =@ComponentScan.Filter(
//                type = FilterType.ASSIGNABLE_TYPE,
//                classes = StudentRepository.class),
//        useDefaultFilters = false
//)

        /////exclude with type annotation//////////
//        basePackages = "org.example",
//        excludeFilters =@ComponentScan.Filter(
//                type = FilterType.ANNOTATION,
//                classes = MyService.class))


        /////include with type annotation//////////
//        basePackages = "org.example",
//        includeFilters ={@ComponentScan.Filter(
//                type = FilterType.ANNOTATION,
//                classes = MyService.class)
//        },
//        useDefaultFilters = false
//)
public class AppConfig {
}
