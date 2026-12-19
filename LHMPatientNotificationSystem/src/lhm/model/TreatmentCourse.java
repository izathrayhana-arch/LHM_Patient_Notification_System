/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;
import java.time.LocalDate;

/**
 *
 * @author Izath
 */
public class TreatmentCourse {
     private String courseId;
    private LocalDate startDate;
    private String status;

    public TreatmentCourse(String courseId,
            LocalDate startDate, String status) {

        this.courseId = courseId;
        this.startDate = startDate;
        this.status = status;
    }

    public String getCourseId() {
        return courseId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public String getStatus() {
        return status;
    }

    public String getCourseDetails() {
        return "Course ID: " + courseId
                + ", Start Date: " + startDate
                + ", Status: " + status;
    }
    
}
