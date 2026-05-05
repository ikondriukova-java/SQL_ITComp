package com.solvd.itcompany.xml;

import com.solvd.itcompany.models.Comment;
import com.solvd.itcompany.models.Project;
import com.solvd.itcompany.models.Task;
import org.xml.sax.helpers.DefaultHandler;

import java.util.ArrayList;
import java.util.List;

public class CompanyHandler extends DefaultHandler {

    private final List<Project> projects = new ArrayList<>();
    private final List<Task>    tasks    = new ArrayList<>();
    private final List<Comment> comments = new ArrayList<>();

    private Project currentProject;
    private Task    currentTask;
    private Comment currentComment;

    private String        context = "";
    private StringBuilder data    = null;

    @Override
    public void startElement(String uri, String localName, String qName,
                             org.xml.sax.Attributes attributes) {
        data = new StringBuilder();
        switch (qName) {
            case "project" -> { currentProject = new Project(); context = "project"; }
            case "task"    -> { currentTask    = new Task();    context = "task";    }
            case "comment" -> { currentComment = new Comment(); context = "comment"; }
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        data.append(new String(ch, start, length));
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        String val = data.toString().trim();
        switch (qName) {

            case "project" -> { projects.add(currentProject);                          context = "";        }
            case "task"    -> { currentTask.setProjectId(currentProject.getId());
                                tasks.add(currentTask);                                 context = "project"; }
            case "comment" -> { currentComment.setTaskId(currentTask.getId());
                                comments.add(currentComment);                           context = "task";    }

            case "id" -> {
                long id = Long.parseLong(val);
                switch (context) {
                    case "project" -> currentProject.setId(id);
                    case "task"    -> currentTask.setId(id);
                    case "comment" -> currentComment.setId(id);
                }
            }

            case "name"      -> { if ("project".equals(context)) currentProject.setName(val); }
            case "ownerId"   -> currentProject.setOwnerId(Long.parseLong(val));

            case "title"     -> currentTask.setTitle(val);
            case "projectId" -> currentTask.setProjectId(Long.parseLong(val));

            case "taskId"    -> currentComment.setTaskId(Long.parseLong(val));
            case "userId"    -> currentComment.setUserId(Long.parseLong(val));
            case "text"      -> currentComment.setText(val);
        }
    }

    public List<Project> getProjects() { return projects; }
    public List<Task>    getTasks()    { return tasks;    }
    public List<Comment> getComments() { return comments; }
}
