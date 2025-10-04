package in.ac.psgtech.theeye.clubserver.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "event_feedback")
public class EventFeedback {

    @Id
    private String id;

    @DocumentReference
    @Indexed
    private Event event;           // Which event

    private String participantName; // Optional if not club member
    private String comment;
    private Integer rating;         // 1-5 stars
    private Date submittedAt;
}
