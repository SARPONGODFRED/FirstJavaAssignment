public class GradeReport { 2 usages
void executeGradeReport(double score) { 1 usages
validateScore(score);

}


void validateScore(double score) {1 usage
    if(score >= 0 && <= 100){
        char grade = calculateLetterGrade(score);
        displayLetterGrade(grade);
    }
    else{
        System.out.println("Invalid Score");
    }
}


char calculateLetterGrade(double score){ 1 usage
    if (score > 80) {
        return 'A';
    }
    else if (score > 70){
        return 'B';
    }
    else if (score > 60){
        return 'C';
    }
    else if (score > 50){
        return 'D';
    }
    else if (score > 40){
        return 'E';
    }
    else {
        return 'F';
    }

}


void displayLetterGrade(char grade){ 1 usage
    if(grade == 'A'){
        System.out.println("Your reults is Excellent");
    }
    else if(grade == 'B'){
        System.out.println("Your results is Very Good");
    }
    else if(grade == 'C'){
        System.out.println("Your results is Good");
    }
    else if(grade == 'D'){
        System.out.println("Your results is Okay");
    }
    else{
        System.out.println("Bad results");
    }
}
}
