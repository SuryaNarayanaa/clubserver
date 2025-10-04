package in.ac.psgtech.theeye.clubserver.service;

import in.ac.psgtech.theeye.clubserver.model.Member;
import in.ac.psgtech.theeye.clubserver.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Get all members
    public  List<Member> getAllMembers()
    {
        return memberRepository.findAll();
    }

    // Get one member by ID
    public  Optional<Member> getMemberById(String id)
    {
        return memberRepository.findById(id);
    }

    // Create new member
    public  Member createMember(Member member)
    {
        return memberRepository.save(member);
    }

    // Update existing member
    public Member updateMember(String id , Member memberDetails)
    {
        return memberRepository.findById(id)
                .map(member -> {
                    member.setName(memberDetails.getName());
                    member.setEmail(memberDetails.getEmail());
                    member.setStatus(memberDetails.getStatus());
                    return memberRepository.save(member);
                }
                )
                .orElseThrow(() -> new RuntimeException("Member not found"));

    }

    // Delete member
    public void deleteMember(String id) {
        memberRepository.deleteById(id);
    }


}