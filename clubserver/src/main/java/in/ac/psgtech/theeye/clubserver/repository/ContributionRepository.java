package in.ac.psgtech.theeye.clubserver.repository;

import in.ac.psgtech.theeye.clubserver.model.Contribution;
import in.ac.psgtech.theeye.clubserver.model.Member;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ContributionRepository extends MongoRepository<Contribution, String> {



    // Find contributions by tags
    List<Contribution> findByTagsContaining(String tag);

    // Find contributions by member
    List<Contribution> findByMember(Member member);

    // Find contributions in a date range
    List<Contribution> findByContributionDateBetween(java.util.Date start, java.util.Date end);
}
