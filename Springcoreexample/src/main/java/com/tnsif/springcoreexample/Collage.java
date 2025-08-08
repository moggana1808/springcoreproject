package com.tnsif.springcoreexample;

public class Collage {

		private Student student;

		public Collage() {
			System.out.println("College object created...");
		}
		
		public void show() {
			System.out.println("Welcome to College ");
			student.display();
		}

		public Student getStudent() {
			return student;
		}

		public void setStudent(Student student) {
			this.student = student;
		}
		
		
}