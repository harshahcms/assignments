package assignments;

public class Assignment2_Arrays {

	public static void main(String[] args) {
		// I have 5 semesters with 6 subjects and 6 status marks
		
String [][][] Semesters = new String [5][2][6];




//Assigning values to 3D array

//I have 5 semesters , each semester has 6 subjects and each subject has subject names and status marks

//semester1 Subject 
Semesters [0][0][0] = "Mathematics1";
Semesters [0][0][1] = "Physics";
Semesters [0][0][2] ="Chemistry";
Semesters [0][0][3] = "Computer programming";
Semesters [0][0][4] = "Engineering Drawing";
Semesters [0][0][5] = "Basics Electrical Eng";
//semester 1 statusmark
Semesters [0][1][0] = "Pass(78)";
Semesters [0][1][1] = "Pass(85)";
Semesters [0][1][2] = "Fail(21)";
Semesters [0][1][3] = "Pass(74)";
Semesters [0][1][4] = "Pass(88)";
Semesters [0][1][5] = "Pass(79)";

//semester2 Subject 

Semesters [1][0][0] = "Mathematics2";
Semesters [1][0][1] = "Mechanics";
Semesters [1][0][2] ="Environmental Science";
Semesters [1][0][3] = "Basic Electronics";
Semesters [1][0][4] = "Engineering Physics";
Semesters [1][0][5] = "Engineering Graphics";

//semester2 statusmark

Semesters [1][1][0] = "Pass(82)";
Semesters [1][1][1] = "Pass(77)";
Semesters [1][1][2] = "Pass(93)";
Semesters [1][1][3] = "Fail(19)";
Semesters [1][1][4] = "Fail(24)";
Semesters [1][1][5] = "Pass(90)";

//semester 3subject 

Semesters [2][0][0] = "Data structures";
Semesters [2][0][1] = "Discrete Mathematics";
Semesters [2][0][2] = "Digital elctronics";
Semesters [2][0][3] = "Operating Systems";
Semesters [2][0][4] = "Signals and Systems";
Semesters [2][0][5] = "Object- oriented prog";

//semester 3 statusmark
Semesters [2][1][0] = "Pass(88)";
Semesters [2][1][1] = "Pass(81)";
Semesters [2][1][2] = "Pass(76)";
Semesters [2][1][3] = "Fail(32)";
Semesters [2][1][4] = "Pass(85)";
Semesters [2][1][5] = "Pass(78)";

//semester4  subject 

Semesters [3][0][0] = "Algorithms";
Semesters [3][0][1] = "Computer networks";
Semesters [3][0][2] ="Database systems";
Semesters [3][0][3] = "Microprocessors";
Semesters [3][0][4] = "Communication eng";
Semesters [3][0][5] = "Software engineering";

//semester 4 statusmark
Semesters [3][1][0] = "Pass(91)";
Semesters [3][1][1] = "Pass(73)";
Semesters [3][1][2] ="Fail(19)";
Semesters [3][1][3] = "Pass(80)";
Semesters [3][1][4] = "Pass(76)";
Semesters [3][1][5] = "Pass(87)";

//semester5 subject 

Semesters [4][0][0] = "Probability and Stats";
Semesters [4][0][1] = "Machine Learning";
Semesters [4][0][2] = "Compiler Design";
Semesters [4][0][3] = "Theory of Computation";
Semesters [4][0][4] = "Embedded Systems";
Semesters [4][0][5] = "Computer graphics";


//semester 5 statusmark
Semesters [4][1][0] = "Pass(86)";
Semesters [4][1][1] = "Pass(88)";
Semesters [4][1][2] = "Pass(84)";
Semesters [4][1][3] = "Pass(95)";
Semesters [4][1][4] = "Pass(73)";
Semesters [4][1][5] = "Pass(90)";


System.out.println("Semester 2 - Subject 4"+ Semesters[1][0][4]);
System.out.println("Semester 2 - Subject 5"+ Semesters[1][0][5]);

//System.out.println("Size of Semesters array:" + semesters.length);









	}

}
