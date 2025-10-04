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
@Document(collection = "members")
@CompoundIndex(name = "dept_batch_idx", def = "{'department': 1, 'batch': 1}")
public class Member {

    @Id
    private String id;

    private String name;
    private String agentName;

    @Indexed(unique = true)            // Prevent duplicate regNums
    private String regNum;
    private Integer year;

    @Indexed
    private List<String> vertical;   // ["admin", "tech"]
    private List<String> subVerticals;
    private String position;

    @Indexed(unique = true)
    private String email;
    private String phone;
    private String photoUrl;

    @Indexed
    private String department;
    private String batch;
    private String section;

    private Date joinDate;
    private Date endDate;
    @Indexed
    private String status;
    // "active", "inactive", "alumni"
    @TextIndexed
    private List<String> skills;

    @DocumentReference(lazy = true) // Lazy load projects
    private List<Project> projects;

    @DocumentReference(lazy = true) // Lazy load contributions
    private List<Contribution> contributions;

    @DocumentReference
    private List<Event> eventsOrganized;

    private Integer points;
    private Integer attendance;

    @TextIndexed
    private List<String> tags;

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date updatedAt;

    @DocumentReference(lazy = true) // Avoid loading full Member object every time
    private Member createdBy;

}
