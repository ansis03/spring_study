package core1.demo.member;

public interface MemberService {

    void join(Member member);
    Member findMember(Long memberId);
}
