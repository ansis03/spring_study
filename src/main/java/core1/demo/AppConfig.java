package core1.demo;

import core1.demo.discount.FixDiscountPolicy;
import core1.demo.member.MemberService;
import core1.demo.member.MemberServiceImpl;
import core1.demo.member.MemoryMemberRepository;
import core1.demo.order.OrderService;
import core1.demo.order.OrderServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public MemberService memberService(){
        return new MemberServiceImpl(memberRepository());
    }

    @Bean
    private static MemoryMemberRepository memberRepository() {
        return new MemoryMemberRepository();
    }

    @Bean
    public OrderService orderService(){
        return new OrderServiceImpl(memberRepository(), discountPolicy());
    }

    @Bean
    private static FixDiscountPolicy discountPolicy() {
        return new FixDiscountPolicy();
    }

}
