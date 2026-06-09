package com.codecrafthub.service;

import com.codecrafthub.exception.CourseNotFoundException;
import com.codecrafthub.exception.InvalidCourseException;
import com.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

  private static final String FILE_NAME = "courses.json";

  private final ObjectMapper objectMapper;

  public CourseService() {
    objectMapper = new ObjectMapper();
    objectMapper.registerModule(new JavaTimeModule());
  }

  @PostConstruct
  public void initializeFile() {

    try {
      File file = new File(FILE_NAME);

      if (!file.exists()) {
        file.createNewFile();
        objectMapper.writeValue(file, new ArrayList<Course>());
      }
    } catch (IOException e) {
      throw new RuntimeException("Unable to create courses.json");
    }
  }

  private List<Course> readCourses() {

    try {
      File file = new File(FILE_NAME);

      if (file.length() == 0) {
        return new ArrayList<>();
      }

      return objectMapper.readValue(
          file,
          new TypeReference<List<Course>>() {
          });

    } catch (IOException e) {
      throw new RuntimeException("Error reading courses.json");
    }
  }

  private void writeCourses(List<Course> courses) {

    try {
      objectMapper.writerWithDefaultPrettyPrinter()
          .writeValue(new File(FILE_NAME), courses);

    } catch (IOException e) {
      throw new RuntimeException("Error writing courses.json");
    }
  }

  private void validateStatus(String status) {

    List<String> validStatuses = List.of(
        "Not Started",
        "In Progress",
        "Completed"
    );

    if (!validStatuses.contains(status)) {
      throw new InvalidCourseException(
          "Status must be one of: Not Started, In Progress, Completed"
      );
    }
  }

  public Course createCourse(Course course) {

    validateStatus(course.getStatus());

    List<Course> courses = readCourses();

    long nextId = courses.stream()
        .mapToLong(Course::getId)
        .max()
        .orElse(0L) + 1;

    course.setId(nextId);
    course.setCreatedAt(LocalDateTime.now());

    courses.add(course);

    writeCourses(courses);

    return course;
  }

  public List<Course> getAllCourses() {
    return readCourses();
  }

  public Course getCourseById(Long id) {

    return readCourses().stream()
        .filter(c -> c.getId().equals(id))
        .findFirst()
        .orElseThrow(() ->
            new CourseNotFoundException(
                "Course with id " + id + " not found"));
  }

  public Course updateCourse(Long id, Course updatedCourse) {

    validateStatus(updatedCourse.getStatus());

    List<Course> courses = readCourses();

    Course existing = courses.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst()
        .orElseThrow(() ->
            new CourseNotFoundException(
                "Course with id " + id + " not found"));

    existing.setName(updatedCourse.getName());
    existing.setDescription(updatedCourse.getDescription());
    existing.setTargetDate(updatedCourse.getTargetDate());
    existing.setStatus(updatedCourse.getStatus());

    writeCourses(courses);

    return existing;
  }

  public void deleteCourse(Long id) {

    List<Course> courses = readCourses();

    boolean removed =
        courses.removeIf(c -> c.getId().equals(id));

    if (!removed) {
      throw new CourseNotFoundException(
          "Course with id " + id + " not found");
    }

    writeCourses(courses);
  }
}