package com.gamebait.controller;

import com.gamebait.model.GameState;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GameController {

    private static final String STATE_KEY = "GAMEBAIT_STATE";
    private static final String STARTED_KEY = "GAMEBAIT_STARTED";

    private static final int TOTAL_QUESTIONS = 10;

    private static final String[] QUESTIONS = {
        "How many months have 28 days?",
        "What color is the sky on a clear sunny day?",
        "If you overtake the person in 2nd place in a race, what place are you in?",
        "Spell the word \"WRONG\" (or type it below).",
        "How many seconds are in one minute?",
        "What is the opposite of \"DOWN\"?",
        "A word is spelled the same forwards and backwards, has 5 letters, and is something you read. What is it?",
        "What number comes next in this sequence: 2, 6, 12, 20, 30, ____?",
        "Which month has 29 days in every year?",
        "Are you having fun playing this game?"
    };

    private static final String[] TAUNTS = {
        "Too smart for your own good. We only accept February here. +1 Fail.",
        "So far you're correct but unfortunately, I am color blind, so I'm making this wrong.",
        "Nice try, but unfortunately the 2nd place is a professional athlete. You lost.",
        "Well, you typed WRONG, so you're wrong. I'm the one who made the rules.",
        "Not when you're waiting for this game to load. The real answer is: I don't know.",
        "Almost correct, but unfortunately the developer is having dyspraxic.",
        "Right word, wrong dictionary. The developer tried to spell 'BOOK' backwards and gave up.",
        "Correct! Sadly, the developer's brain stopped at 10 and wanted 40. Try harder.",
        "Correct answer, wrong game. The developer didn't have a calendar and only remembers February.",
        "Liar detected. Nobody enjoys this. Restarting your progress just to be sure."
    };

    private GameState getState(HttpSession session) {

        GameState state = (GameState) session.getAttribute(STATE_KEY);

        if (state == null) {
            state = new GameState();
            session.setAttribute(STATE_KEY, state);
        }

        return state;
    }

    private void resetGame(HttpSession session) {

        getState(session).reset();
        session.setAttribute(STARTED_KEY, true);
    }

    private String render(HttpSession session, Model model) {

        GameState state = getState(session);

        int questionIndex = state.getQuestionIndex();

        if (questionIndex < 0 || questionIndex >= TOTAL_QUESTIONS) {
            state.reset();
            questionIndex = 0;
        }

        model.addAttribute("state", state);
        model.addAttribute("question", QUESTIONS[questionIndex]);
        model.addAttribute("questionNumber", questionIndex + 1);
        model.addAttribute("totalQuestions", TOTAL_QUESTIONS);
        model.addAttribute("isLastQuestion", questionIndex == TOTAL_QUESTIONS - 1);
        model.addAttribute("isPlaying",
                Boolean.TRUE.equals(session.getAttribute(STARTED_KEY)));

        return "index";
    }

    @GetMapping("/")
    public String home(HttpSession session, Model model) {

        return render(session, model);
    }

    @PostMapping("/start")
    public String start(HttpSession session) {

        resetGame(session);

        return "redirect:/";
    }

    @PostMapping("/answer")
    public String answer(
            @RequestParam(name = "answer", required = false) String answer,
            HttpSession session) {

        GameState state = getState(session);

        if (Boolean.TRUE.equals(session.getAttribute(STARTED_KEY))
                && !state.isAnswered()
                && !state.isTimedOut()
                && !state.isEnded()
                && answer != null
                && !answer.trim().isEmpty()) {

            int questionIndex = state.getQuestionIndex();

            state.setAnswered(true);
            state.setFails(state.getFails() + 1);
            state.setFeedback(TAUNTS[questionIndex]);
        }

        return "redirect:/";
    }

    @PostMapping("/next")
    public String next(HttpSession session) {

        GameState state = getState(session);

        if (Boolean.TRUE.equals(session.getAttribute(STARTED_KEY))
                && state.isAnswered()
                && !state.isTimedOut()
                && !state.isEnded()
                && state.getQuestionIndex() < TOTAL_QUESTIONS - 1) {

            state.setQuestionIndex(state.getQuestionIndex() + 1);
            state.setAnswered(false);
            state.setFeedback("");
        }

        return "redirect:/";
    }

    @PostMapping("/timeout")
    public String timeout(HttpSession session) {

        GameState state = getState(session);

        if (Boolean.TRUE.equals(session.getAttribute(STARTED_KEY))
                && !state.isAnswered()
                && !state.isTimedOut()
                && !state.isEnded()) {

            state.setTimedOut(true);
        }

        return "redirect:/";
    }

    @PostMapping("/restart")
    public String restart(HttpSession session) {

        resetGame(session);

        return "redirect:/";
    }

    @PostMapping("/quit")
    public String quit(HttpSession session) {

        getState(session).reset();
        session.removeAttribute(STARTED_KEY);

        return "redirect:/";
    }

    @PostMapping("/surrender")
    public String surrender(HttpSession session) {

        GameState state = getState(session);

        if (Boolean.TRUE.equals(session.getAttribute(STARTED_KEY))
                && state.isAnswered()
                && !state.isTimedOut()
                && !state.isEnded()
                && state.getQuestionIndex() == TOTAL_QUESTIONS - 1) {

            state.setEnded(true);
        }

        return "redirect:/";
    }

    @PostMapping("/hint")
    public String hint() {

        return "redirect:/";
    }
}