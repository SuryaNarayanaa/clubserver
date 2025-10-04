package in.ac.psgtech.theeye.clubserver.repository;

import in.ac.psgtech.theeye.clubserver.model.Member;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MemberRepository extends MongoRepository<Member, String> {

    // Find members by status: active/inactive/alumni
    List<Member> findByStatus(String status);

    // Find members by vertical
    List<Member> findByVerticalContaining(String vertical);

    // Find members by department and batch
    List<Member> findByDepartmentAndBatch(String department, String batch);

    // Find members by skill (text search)
    List<Member> findBySkillsContaining(String skill);

    // Find members by tags
    List<Member> findByTagsContaining(String tag);
}

