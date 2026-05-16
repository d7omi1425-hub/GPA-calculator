//Abdulrahman Alzahrani SWE

/** << calculating GPA >>
 * 	GPA = totalPoints / totalHours
 * 	
 * 	Source https://arts.ksu.edu.sa/sites/arts.ksu.edu.sa/files/imce_images/student_handbook_-_cfy.pdf
 * 	page 19
 * 
 */
import java.io.Serializable;

public class GPA implements Serializable {
	private double gpa;
	private Course[] courses;
	private int coursesCount;
	private int previousHours;
	private double previousGPA;

	public GPA(int n) {
		courses = new Course[100];

	}

	public void addCourse(Course course) {
		if (courses.length == coursesCount) {
			return;
		} else {
			courses[coursesCount] = course;
			coursesCount++;
			calculateGPA();
		}
	}

	public boolean removeCourse(int index) {
		if (index >= 0 && index < coursesCount) {
			for (int i = index; i < coursesCount - 1; i++) {
				courses[i] = courses[i + 1];
			}
			courses[coursesCount - 1] = null;
			coursesCount--;
			calculateGPA();
			return true;
		}
		return false;

	}

	public void calculateGPA() {
		int totalHours = 0;
		double totalPoints = 0;
		for (int i = 0; i < coursesCount; i++) {
			totalHours += courses[i].getHours();
			totalPoints += courses[i].getPoints();
		}
		gpa = (totalPoints + (previousHours * previousGPA)) / (totalHours + previousHours); // GPA

	}

	public Course getACourse(int n) {
		if (n < coursesCount) {
			return courses[n];
		} else
			return null; // handle null return at main
	}

	public double getGpa() {
		return gpa;
	}

	public Course[] getCourses() {
		return courses;
	}

	public int getCoursesCount() {
		return coursesCount;
	}

	public int getPreviousHours() {
		return previousHours;
	}

	public void setPreviousHours(int previousHours) {
		this.previousHours = previousHours;
	}

	public double getPreviousGPA() {
		return previousGPA;
	}

	public void setPreviousGPA(double previousGPA) {
		this.previousGPA = previousGPA;
	}

	

}
