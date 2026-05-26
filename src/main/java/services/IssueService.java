package services;

import exceptions.EmptyTitleException;
import exceptions.InvalidSeverityException;
import models.Bug;
import models.Issue;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class IssueService {
    private final List<Issue> issues = new ArrayList<>();
    private static final List<String> VALID_SEVERITIES = List.of("Low", "Medium", "High");

    public void addIssue(Issue issue) throws EmptyTitleException, InvalidSeverityException {
        if (issue.getTitle() == null || issue.getTitle().isBlank())
            throw new EmptyTitleException();
        if (issue instanceof Bug bug && !VALID_SEVERITIES.contains(bug.getSeverity()))
            throw new InvalidSeverityException(bug.getSeverity());
        issues.add(issue);
        System.out.println(issue.getType() + " added successfully.");
    }

    public void displayAllIssues() {
        if (issues.isEmpty()) { System.out.println("No issues found."); return; }
        issues.forEach(Issue::displayDetails);
    }

    public List<Issue> getIssuesByType(String type) {
        return issues.stream()
                .filter(i -> i.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
}
