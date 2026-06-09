package com.codecrafthub.controller;

import com.codecrafthub.exception.CourseNotFoundException;
import com.codecrafthub.exception.InvalidCourseException;
import com.codecrafthub.model.Course;
import com.codecrafthub.service.CourseService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

  private final CourseService courseService;

  public CourseController(CourseService courseService) {
    this.courseService = courseService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Course createCourse(
      @Valid @RequestBody Course course) {

    return courseService.createCourse(course);
  }

  @GetMapping
  public List<Course> getAllCourses() {
    return courseService.getAllCourses();
  }

  @GetMapping("/{id}")
  public Course getCourse(@PathVariable Long id) {
    return courseService.getCourseById(id);
  }

  @PutMapping("/{id}")
  public Course updateCourse(
      @PathVariable Long id,
      @Valid @RequestBody Course course) {

    return courseService.updateCourse(id, course);
  }

  @DeleteMapping("/{id}")
  public Map<String, String> deleteCourse(
      @PathVariable Long id) {

    courseService.deleteCourse(id);

    return Map.of(
        "message",
        "Course deleted successfully"
    );
  }



  @GetMapping("/stats")
  public Map<String, Object> getCourseStatistics() {

    List<Course> courses = courseService.getAllCourses();

    long totalCourses = courses.size();

    long notStartedCount = courses.stream()
        .filter(course -> "Not Started".equals(course.getStatus()))
        .count();

    long inProgressCount = courses.stream()
        .filter(course -> "In Progress".equals(course.getStatus()))
        .count();

    long completedCount = courses.stream()
        .filter(course -> "Completed".equals(course.getStatus()))
        .count();

    Map<String, Object> stats = new HashMap<>();

    stats.put("total_courses", totalCourses);

    Map<String, Long> statusCounts = new HashMap<>();
    statusCounts.put("Not Started", notStartedCount);
    statusCounts.put("In Progress", inProgressCount);
    statusCounts.put("Completed", completedCount);

    stats.put("status_breakdown", statusCounts);

    return stats;
  }







  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String, String> handleValidation(
      MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();

    ex.getBindingResult()
        .getFieldErrors()
        .forEach(error ->
            errors.put(
                error.getField(),
                error.getDefaultMessage()));

    return errors;
  }

  @ExceptionHandler(CourseNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public Map<String, String> handleNotFound(
      CourseNotFoundException ex) {

    return Map.of(
        "error",
        ex.getMessage()
    );
  }

  @ExceptionHandler(InvalidCourseException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String, String> handleInvalidStatus(
      InvalidCourseException ex) {

    return Map.of(
        "error",
        ex.getMessage()
    );
  }

  @ExceptionHandler(RuntimeException.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public Map<String, String> handleFileError(
      RuntimeException ex) {

    return Map.of(
        "error",
        ex.getMessage()
    );
  }
}