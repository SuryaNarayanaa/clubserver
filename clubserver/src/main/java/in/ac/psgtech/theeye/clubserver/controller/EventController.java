package in.ac.psgtech.theeye.clubserver.controller;

import in.ac.psgtech.theeye.clubserver.model.Event;
import in.ac.psgtech.theeye.clubserver.model.Member;
import in.ac.psgtech.theeye.clubserver.service.EventService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Date;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable String id) {
        return eventService.getEventById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable String id, @RequestBody Event event) {
        return eventService.updateEvent(id, event);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable String id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }


    //   Find by tag
    @GetMapping("/search/by-tag")
    public List<Event> getEventsByTag(@RequestParam String tag) {
        return eventService.getEventsByTag(tag);
    }

    //   Find between dates
    @GetMapping("/search/by-date")
    public List<Event> getEventsBetweenDates(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date start,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date end) {
        return eventService.getEventsBetweenDates(start, end);
    }

    //   Upcoming
    @GetMapping("/search/upcoming")
    public List<Event> getUpcomingEvents() {
        return eventService.getUpcomingEvents();
    }

    //   Past
    @GetMapping("/search/past")
    public List<Event> getPastEvents() {
        return eventService.getPastEvents();
    }

    //   By organizer
    @GetMapping("/search/by-organizer/{memberId}")
    public List<Event> getEventsByOrganizer(@PathVariable String memberId) {
        Member member = new Member(); // dummy object with ID
        member.setId(memberId);
        return eventService.getEventsByOrganizer(member);
    }

    //   By name
    @GetMapping("/search/by-name")
    public List<Event> searchEventsByName(@RequestParam String name) {
        return eventService.searchEventsByName(name);
    }



}
