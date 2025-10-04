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
@Document(collection = "projects")
public class Project {

    @Id
    private String id;

    private String name;
    private String description;

    @DocumentReference(lazy = true)
    private List<Member> members;                  // Members involved in the project

    @TextIndexed
    private List<String> tags;                      // e.g., "tech", "AI", "hackathon"

    private Date startDate;
    private Date endDate;

    @Indexed
    private String status;                          // "ongoing", "completed", "archived"

    @DocumentReference(lazy = true)
    private List<Contribution> relatedContributions; // Optional references to contributions

    private String githubRepoUrl;                   // GitHub repository URL
    private String demoVideoUrl;                    // Demo video link (YouTube/Vimeo etc.)
    private String liveAppUrl;                      // Live app deployment URL

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date updatedAt;
}
