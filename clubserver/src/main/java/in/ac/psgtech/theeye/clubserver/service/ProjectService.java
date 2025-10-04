package in.ac.psgtech.theeye.clubserver.service;

import in.ac.psgtech.theeye.clubserver.model.Project;
import in.ac.psgtech.theeye.clubserver.repository.ProjectRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // Get all projects
    public  List<Project> getAllProjects()
    {
        return projectRepository.findAll();
    }

    // Get one project by ID
    public  Optional<Project> getProjectById(String id)
    {
        return projectRepository.findById(id);
    }

    // Create new project
    public  Project createProject(Project project)
    {
        return projectRepository.save(project);
    }

    // Update existing project
    public Project updateProject(String id, Project projectDetails) {
        return projectRepository.findById(id)
                .map(project -> {
                    project.setName(projectDetails.getName());
                    project.setDescription(projectDetails.getDescription());
                    project.setStatus(projectDetails.getStatus());
                    project.setGithubRepoUrl(projectDetails.getGithubRepoUrl());
                    project.setDemoVideoUrl(projectDetails.getDemoVideoUrl());
                    project.setLiveAppUrl(projectDetails.getLiveAppUrl());
                    project.setTags(projectDetails.getTags());
                    project.setMembers(projectDetails.getMembers()); // if you track which members contributed
                    return projectRepository.save(project);
                })
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }


    // Delete project
    public void deleteProject(String id) {
        projectRepository.deleteById(id);
    }

    //Search projects by status
    public List<Project> getProjectsByStatus(String status) {
        return projectRepository.findByStatus(status);
    }

    //Search projects by tags
    public List<Project> getProjectsByTag(String tag) {
        return projectRepository.findByTagsContaining(tag);
    }

    //Search projects by memID
    public List<Project> getProjectsByMemberId(String memberId) {
        return projectRepository.findByMembers_Id(memberId);
    }

    public List<Project> searchProjectsByName(String keyword) {
        return projectRepository.findByNameRegex(".*" + keyword + ".*");
    }

    public List<Project> getProjectsByCreationDateRange(Date start, Date end) {
        return projectRepository.findByCreatedAtBetween(start, end);
    }

    public List<Project> getProjectsSortedByPoints() {
        return projectRepository.findAll(Sort.by(Sort.Direction.DESC, "points"));
    }

    public List<Project> getProjectsSortedByUpdatedAt() {
        return projectRepository.findAll(Sort.by(Sort.Direction.DESC, "updatedAt"));
    }










}