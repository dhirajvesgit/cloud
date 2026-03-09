package ui;

public class Question {
    //for question text and all mcq options
    String question, a, b, c, d, correct;
   //Constructor object banate time values receive karta hai
    public Question(String q, String a, String b, String c, String d, String correct) {
        //this for current object refer
        this.question = q;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.correct = correct;
    }
    //Constructor database se aayi values receive karta hai aur
    //un values ko Question class ke variables mein store kar deta hai.
    //Har database row  question object
}
