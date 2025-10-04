package in.ac.psgtech.theeye.clubserver.model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.TextIndexed;

import java.util.Date;
import java.util.List;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "events")
public class Event {

    @Id
    private String id;

    private String name;

    private List<String> type;   // ["admin", "tech"]
    private String description;
    @TextIndexed
    private List<String> tags;//  "workshop", "hackathon", "ctf"
    @Indexed
    private Date eventStartDate;        // Start of the event
    private Date eventEndDate;          // End of the event

    @DocumentReference(lazy = true)
    private List<Member> organizers;    // Members who organized the event

    private String location;

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date updatedAt;
}
