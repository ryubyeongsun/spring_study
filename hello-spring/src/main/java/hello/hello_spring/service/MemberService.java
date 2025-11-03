package hello.hello_spring.service;

import hello.hello_spring.domain.Member;
import hello.hello_spring.repository.MemberRepository;
import hello.hello_spring.repository.MemoryMemberRepository;
<<<<<<< HEAD
=======
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
>>>>>>> 686cadb (-add)

import java.util.List;
import java.util.Optional;

<<<<<<< HEAD
=======
@Service
>>>>>>> 686cadb (-add)
public class MemberService {

    private final MemberRepository memberRepository;

<<<<<<< HEAD
=======
    @Autowired
>>>>>>> 686cadb (-add)
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    /**
     * 회원가입
     */
    public Long join(Member member) {

        validateDuplicateMember(member); //중복 회원 검증
        memberRepository.save(member);
        return member.getId();
    }

    private void validateDuplicateMember(Member member) {
        memberRepository.findByName(member.getName())
<<<<<<< HEAD
                        .ifPresent(m -> {
                            throw new IllegalStateException("이미 존재하는 회원입니다.");
                        });
=======
            .ifPresent(m -> {
                throw new IllegalStateException("이미 존재하는 회원입니다.");
            });
>>>>>>> 686cadb (-add)
    }

    /**
     * 전체 회원 조회
     */
<<<<<<< HEAD
    public List<Member> findMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> findeOne(Long memberId) {
=======
    public List<Member> findMembers(){
        return memberRepository.findAll();
    }

    public Optional<Member> findOne(Long memberId){
>>>>>>> 686cadb (-add)
        return memberRepository.findById(memberId);
    }

}
