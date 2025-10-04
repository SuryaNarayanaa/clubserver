package in.ac.psgtech.theeye.clubserver.service;

import in.ac.psgtech.theeye.clubserver.model.Event;
import in.ac.psgtech.theeye.clubserver.model.Member;
import in.ac.psgtech.theeye.clubserver.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository  eventRepository ;

    public EventService(EventRepository  eventRepository ) {
        this.eventRepository  = eventRepository ;
    }

    // Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Get event by ID
    public Optional<Event> getEventById(String id) {
        return eventRepository.findById(id);
    }

    // Create a new event
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    // Update existing event
    public Event updateEvent(String id, Event eventDetails) {
        return eventRepository.findById(id)
                .map(event -> {
                    event.setName(eventDetails.getName());
                    event.setDescription(eventDetails.getDescription());
                    event.setLocation(eventDetails.getLocation());
                    event.setEventStartDate(eventDetails.getEventStartDate());
                    event.setEventEndDate(eventDetails.getEventEndDate());
                    event.setOrganizers(eventDetails.getOrganizers());
                    event.setTags(eventDetails.getTags());
                    return eventRepository.save(event);
                })
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }


    // Delete event
    public void deleteEvent(String id) {
        eventRepository .deleteById(id);
    }

    // Additional helper: find by tag
    public List<Event> getEventsByTag(String tag) {
        return eventRepository .findByTagsContaining(tag);
    }

    // Get events between start and end date
    public List<Event> getEventsBetweenDates(Date start, Date end) {
        return eventRepository.findByEventStartDateBetween(start, end);
    }

    // Get upcoming events
    public List<Event> getUpcomingEvents() {
        Date today = new Date();
        return eventRepository.findByEventStartDateAfter(today);
    }

    // Get past events
    public List<Event> getPastEvents() {
        Date today = new Date();
        return eventRepository.findByEventEndDateBefore(today);
    }

    // Get events by a specific organizer
    public List<Event> getEventsByOrganizer(Member organizer) {
        return eventRepository.findByOrganizersContains(organizer);
    }

    // Search events by name
    public List<Event> searchEventsByName(String name) {
        return eventRepository.findByNameContainingIgnoreCase(name);
    }



}
