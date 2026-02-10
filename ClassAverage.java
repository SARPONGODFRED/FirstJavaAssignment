public class ClassAverage{ no usages
double calculateClassAverage(double score1, double score2){ no usages
double answer = (score1 + score2)/2;
System.out.println(answer);
return answer;
}

double calculateClassAverage(double score1, double score2, double score3){ nousages
double answer = (score1 + score2 + score3)/3;
System.out.println(answer);
return answer;

}

double calculateClassAverage(double[]  score){no usages
double sum = 0;
for (int i = 0; i < score.lenght; i++){

    sum = score[i] + sum;

}
double answer = (sum)/score.lenght;
System.out.println(answer)
return answer;
}
}