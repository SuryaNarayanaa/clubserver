package in.ac.psgtech.theeye.clubserver.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.index.TextIndexed;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "contributions")
public class Contribution {

    @Id
    private String id;

    private String title;                 // Name of the contribution
    private String description;

    @DocumentReference(lazy = true)
    private Member member;

    @TextIndexed
    private List<String> tags;

    private Date contributionDate;        // When it happened

    private Integer points;               // Optional scoring / recognition

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date updatedAt;
}