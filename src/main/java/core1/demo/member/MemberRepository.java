package core1.demo.member;

public interface MemberRepository {
    void save(Member member);
    Member findById(Long memberId);
}
