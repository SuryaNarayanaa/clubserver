package in.ac.psgtech.theeye.clubserver.controller;

import in.ac.psgtech.theeye.clubserver.model.Contribution;
import in.ac.psgtech.theeye.clubserver.model.Member;
import in.ac.psgtech.theeye.clubserver.service.ContributionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/contributions")
public class ContributionController {

    private final ContributionService contributionService;

    public ContributionController(ContributionService contributionService) {
        this.contributionService = contributionService;
    }

    // Get all contributions
    @GetMapping
    public List<Contribution> getAllContributions() {
        return contributionService.getAllContributions();
    }

    // Get contribution by ID
    @GetMapping("/{id}")
    public ResponseEntity<Contribution> getContributionById(@PathVariable String id) {
        return contributionService.getContributionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new contribution
    @PostMapping
    public Contribution createContribution(@RequestBody Contribution contribution) {
        return contributionService.createContribution(contribution);
    }

    // Update contribution
    @PutMapping("/{id}")
    public Contribution updateContribution(@PathVariable String id, @RequestBody Contribution contribution) {
        return contributionService.updateContribution(id, contribution);
    }

    // Delete contribution
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContribution(@PathVariable String id) {
        contributionService.deleteContribution(id);
        return ResponseEntity.noContent().build();
    }

    // Find contributions by tag
    @GetMapping("/tag/{tag}")
    public List<Contribution> getContributionsByTag(@PathVariable String tag) {
        return contributionService.getContributionsByTag(tag);
    }

    // Find contributions by member (using memberId)
    @GetMapping("/member/{memberId}")
    public List<Contribution> getContributionsByMember(@PathVariable String memberId) {
        // Here you’d normally fetch Member by ID first,
        // but if you just need ID reference, you can create a Member object with only id
        Member member = new Member();
        member.setId(memberId);
        return contributionService.getContributionsByMember(member);
    }

    // Find contributions between dates
    @GetMapping("/date-range")
    public List<Contribution> getContributionsBetweenDates(
            @RequestParam("start") Date start,
            @RequestParam("end") Date end) {
        return contributionService.getContributionsBetweenDates(start, end);
    }
}
