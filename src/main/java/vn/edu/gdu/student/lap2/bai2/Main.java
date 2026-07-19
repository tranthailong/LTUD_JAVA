package vn.edu.gdu.student.lap2.bai2;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vn.edu.gdu.student.lap2.bai2.config.AppConfig;
import vn.edu.gdu.student.lap2.bai2.services.CommentService;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        CommentService service1 =
                context.getBean(CommentService.class);

        CommentService service2 =
                context.getBean(CommentService.class);

        System.out.println(service1);
        System.out.println(service2);

        System.out.println();
        System.out.println("Cùng bean? " + (service1 == service2));

        context.close();
    }
}