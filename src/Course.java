//Abdulrahman Alzahrani SWE

import java.io.Serializable;

/**<< grading criteria >>
  * ~~~~~Weighed grades~~~~~
  * A+ = 5.0      A = 4.75
  * B+ = 4.5      B = 4.0
  * C+ = 3.5      C = 3.0 
  * D+ = 2.5      D = 2.0
  * F  = 1.0
  * ~~~~~~~~~Points~~~~~~~~~
  * Points = hours * weighedGrade
  * 
  * Source https://dar.ksu.edu.sa/sites/dar.ksu.edu.sa/files/users/user983/REGULATIONS-30-10-2023.pdf
  * page   36
  */

public class Course implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	private int hours;
	private double weighedGrade;
	private double points;
	public Course(String name, int hours, double weighedGrade) {
		this.name = name;
		this.hours = hours;
		this.weighedGrade = weighedGrade;
		this.points = hours * weighedGrade;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getHours() {
		return hours;
	}
	public void setHours(int hours) {
		this.hours = hours;
	}
	public double getWeighedGrade() {
		return weighedGrade;
	}
	public void setWeighedGrade(double weighedGrade) {
		this.weighedGrade = weighedGrade;
	}
	public double getPoints() {
		return points;
	}
	public void setPoints(double points) {
		this.points = points;
	}
	
	
	
	
}
