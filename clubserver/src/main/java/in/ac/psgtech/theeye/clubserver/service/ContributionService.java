package in.ac.psgtech.theeye.clubserver.service;

import in.ac.psgtech.theeye.clubserver.model.Contribution;
import in.ac.psgtech.theeye.clubserver.model.Member;
import in.ac.psgtech.theeye.clubserver.repository.ContributionRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ContributionService {

    private final ContributionRepository contributionRepository;

    public ContributionService(ContributionRepository contributionRepository) {
        this.contributionRepository = contributionRepository;
    }

    // Get all contributions
    public List<Contribution> getAllContributions() {
        return contributionRepository.findAll();
    }

    // Get contribution by ID
    public Optional<Contribution> getContributionById(String id) {
        return contributionRepository.findById(id);
    }

    // Create a new contribution
    public Contribution createContribution(Contribution contribution) {
        return contributionRepository.save(contribution);
    }

    // Update existing contribution
    public Contribution updateContribution(String id, Contribution contributionDetails) {
        return contributionRepository.findById(id)
                .map(contribution -> {
                    contribution.setTitle(contributionDetails.getTitle());
                    contribution.setDescription(contributionDetails.getDescription());
                    contribution.setMember(contributionDetails.getMember());
                    contribution.setTags(contributionDetails.getTags());
                    contribution.setContributionDate(contributionDetails.getContributionDate());
                    contribution.setPoints(contributionDetails.getPoints());
                    return contributionRepository.save(contribution);
                })
                .orElseThrow(() -> new RuntimeException("Contribution not found"));
    }

    // Delete contribution
    public void deleteContribution(String id) {
        contributionRepository.deleteById(id);
    }

    // Additional helper: find by tag
    public List<Contribution> getContributionsByTag(String tag) {
        return contributionRepository.findByTagsContaining(tag);
    }

    // Additional helper: find by member
    public List<Contribution> getContributionsByMember(Member member) {
        return contributionRepository.findByMember(member);
    }

    // Additional helper: find by date range
    public List<Contribution> getContributionsBetweenDates(Date start, Date end) {
        return contributionRepository.findByContributionDateBetween(start, end);
    }
}
