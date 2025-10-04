package in.ac.psgtech.theeye.clubserver.repository;

import in.ac.psgtech.theeye.clubserver.model.Event;
import in.ac.psgtech.theeye.clubserver.model.Project;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Date;
import java.util.List;

public interface ProjectRepository extends MongoRepository<Project, String> {

    // Find projects by status: ongoing/completed/archived
    List<Project> findByStatus(String status);

    // Find projects by tag
    List<Project> findByTagsContaining(String tag);

    // Find projects involving a specific member
List<Project> findByMembersContaining(String memberId);

    // Find projects involving member
    List<Project> findByMembers_Id(String memberId);

    List<Project> findByNameRegex(String regex);

    List<Project> findByCreatedAtBetween(Date start, Date end);



}
