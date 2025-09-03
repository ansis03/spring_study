package core1.demo;

import core1.demo.member.Grade;
import core1.demo.member.Member;
import core1.demo.member.MemberService;
import core1.demo.member.MemberServiceImpl;
import core1.demo.order.Order;
import core1.demo.order.OrderService;
import core1.demo.order.OrderServiceImpl;

public class OrderApp {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        MemberService memberService = appConfig.memberService();
        OrderService orderService = appConfig.orderService();

        long memberId = 1L;
        Member member = new Member(memberId, "memberA", Grade.VIP);
        memberService.join(member);

        Order order = orderService.createOrder(memberId, "itmeA", 10000);

        System.out.println("order = " + order);
    }
}
