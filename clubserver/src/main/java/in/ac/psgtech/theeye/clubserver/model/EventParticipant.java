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
@Document(collection = "event_participants")
public class EventParticipant {

    @Id
    private String id;

    private String name;
    private String email;
    private String phone;          // optional

    @DocumentReference

    @Indexed
    private Event event;           // The event they attended

    private Date registrationDate;
}
