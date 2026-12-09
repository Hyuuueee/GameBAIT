package com.gamebait.model;

public class GameState {
    private int questionIndex = 0;
    private int fails = 0;
    private boolean answered = false;
    private boolean timedOut = false;
    private boolean ended = false;
    private String feedback = "";

    public int getQuestionIndex() { return questionIndex; }
    public void setQuestionIndex(int questionIndex) { this.questionIndex = questionIndex; }
    public int getFails() { return fails; }
    public void setFails(int fails) { this.fails = fails; }
    public boolean isAnswered() { return answered; }
    public void setAnswered(boolean answered) { this.answered = answered; }
    public boolean isTimedOut() { return timedOut; }
    public void setTimedOut(boolean timedOut) { this.timedOut = timedOut; }
    public boolean isEnded() { return ended; }
    public void setEnded(boolean ended) { this.ended = ended; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public void reset() {
        questionIndex = 0;
        fails = 0;
        answered = false;
        timedOut = false;
        ended = false;
        feedback = "";
    }
}
