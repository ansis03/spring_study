package core1.demo.discount;

import core1.demo.member.Grade;
import core1.demo.member.Member;

public class RateDiscountPolicy implements DiscountPolicy{

    private int discountPercent = 10;

    @Override
    public int discount(Member member, int price) {
        if(member.getGrade() == Grade.VIP){
            return price*discountPercent/10;
        }else{
            return 0;
        }
    }
}
