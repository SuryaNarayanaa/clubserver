package in.ac.psgtech.theeye.clubserver.repository;

import in.ac.psgtech.theeye.clubserver.model.Event;
import in.ac.psgtech.theeye.clubserver.model.Member;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Date;
import java.util.List;

public interface EventRepository extends MongoRepository<Event, String> {

    // Find events by type: tech/nontech/both
    List<Event> findByTypeContaining(String type);

    // Find events by tags
    List<Event> findByTagsContaining(String tag);

    // Find upcoming events in a date range
    List<Event> findByEventStartDateBetween(Date start, Date end);

    // Find upcoming events
    List<Event> findByEventStartDateAfter(Date date);

    //past evetns
    List<Event> findByEventEndDateBefore(Date date);


    // Find events organized by a member
    List<Event> findByOrganizersContains(Member memberId);

    // Search events by name
    List<Event> findByNameContainingIgnoreCase(String name);

    // Search by name (partial, case-insensitive)
    List<Event> findByNameRegex(String regex);

}
