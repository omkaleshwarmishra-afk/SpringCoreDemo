package in.omkaleshvar;

import in.strikes.CartService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext  context = new AnnotationConfigApplicationContext(AppConfig.class );
          OrderService order = context.getBean(OrderService.class);
          order.placeOrder();

//        CartService cs =  context.getBean(CartService.class);
//        cs.addToCart();

//          PaymentService payment = context.getBean(PaymentService.class);
//          payment.pay();


//        PaymentService service =  new PaymentService();
//
//
//         OrderService order = new OrderService(service);
//         order.placeOrder();

//         Student s1 = new Student();
//         Class<Student> c1 = Student.class;
    }
}
 // class Student {
//    private String name;
//    private int age;
//
//    public Student(){ 
//
//    }
//    public void getAttendence(){
//
//    }
//    public void print(){
//
//    }
//}