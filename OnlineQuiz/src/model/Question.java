package model;

public class Question {
    private int quizId;
    private String questionText;
    private String optionA, optionB, optionC, optionD;
    private String correctOption;

    public Question(int quizId, String questionText, String optionA, String optionB,
                    String optionC, String optionD, String correctOption) {
        this.quizId = quizId;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
    }

    public int getQuizId() { return quizId; }
    public String getQuestionText() { return questionText; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public String getCorrectOption() { return correctOption; }
}