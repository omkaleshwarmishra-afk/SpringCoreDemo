package in.omkaleshvar;

import in.omkaleshvar.payment.CardPayment;
import in.omkaleshvar.payment.PaymentService;
import in.omkaleshvar.payment.UpiPayment;
import in.strikes.CartService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.omkaleshvar")
public class AppConfig {

    @Bean
    public  User createUser() {
        return new User("om" , 22);
    }

    @Bean
    public CartService createCartService(){
        return new CartService();
    }

    @Bean
    public PaymentService createCardPayment(){
         return new CardPayment();
    }
    @Bean
    public OrderService createOrderService(PaymentService paymentService){
        return new OrderService( ) ;
    }
}
