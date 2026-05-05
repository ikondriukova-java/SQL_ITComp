package com.solvd.itcompany.xml;

import com.solvd.itcompany.models.Comment;
import com.solvd.itcompany.models.Project;
import com.solvd.itcompany.models.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class XMLParserSAX {

    private static final Logger logger = LoggerFactory.getLogger(XMLParserSAX.class);

    public static void main(String[] args) {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        try (InputStream is = XMLParserSAX.class.getClassLoader().getResourceAsStream("company.xml")) {
            CompanyHandler handler = new CompanyHandler();
            factory.newSAXParser().parse(is, handler);

            List<Project> projects = handler.getProjects();
            List<Task>    tasks    = handler.getTasks();
            List<Comment> comments = handler.getComments();

            logger.info(" Projects ");
            for (Project p : projects) logger.info("{}", p);
            logger.info(" Tasks ");
            for (Task t : tasks)       logger.info("{}", t);
            logger.info(" Comments ");
            for (Comment c : comments) logger.info("{}", c);

        } catch (ParserConfigurationException | SAXException | IOException e) {
            logger.error("Failed to parse company.xml", e);
        }
    }
}
