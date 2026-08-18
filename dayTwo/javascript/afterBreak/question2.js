


let letterGrade = function( score1, score2, score3){

 let averageScore = ( score1 + score2 + score3)/3;
 
 if (averageScore <= 90 && averageScore >= 100){
 
    return 'A';
 }
 
 else if (averageScore <= 80 && averageScore < 90){
 
    return 'B';
 }


else if (averageScore <= 70 && averageScore < 80){
 
    return 'C';
 }

else if (averageScore <= 60 && averageScore < 70){
 
    return 'D';
 }
 
 else if (averageScore <= 0 && averageScore < 60){
 
    return 'B';
 }
 
 else {
 console.log("invalid input");
 }


