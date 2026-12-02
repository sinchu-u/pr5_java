package org.example;

public class TestFinder {
    public enum State {
        S, S1, S2, S3, F
    }

    public State find(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Рядок не може бути пустим.");
        }
        State state = State.S;

        for (char symbol : input.toCharArray()) {
            switch (state) {
                case S:
                    state = (symbol == 'T') ? State.S1 : State.S;
                    break;
                case S1:
                    if (symbol == 'E') {
                        state = State.S2;
                    } else if (symbol == 'T') {
                        state = State.S1;
                    } else {
                        state = State.S;
                    }
                    break;
                case S2:
                    if (symbol == 'S') {
                        state = State.S3;
                    } else if (symbol == 'T') {
                        state = State.S1;
                    } else {
                        state = State.S;
                    }
                    break;
                case S3:
                    state = (symbol == 'T') ? State.F : State.S;
                    break;
                case F:
                    break;
            }
        }
        return state;
    }
}
