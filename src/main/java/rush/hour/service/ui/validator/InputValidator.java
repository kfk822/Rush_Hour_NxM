package rush.hour.service.ui.validator;

import rush.hour.model.BeforeGameChoice;
import rush.hour.model.InGameChoice;
import rush.hour.model.InputType;
import rush.hour.model.MapTypes;

public class InputValidator {

    public boolean isValidInput(String input, InputType inputType) {
        if (input == null || inputType == null){
            return false;
        }

        switch (inputType) {
            case NAME, MAP_FILE_NAME -> {
                return !(input.isEmpty() || input.contains(" "));
            }
            case BEFORE_GAME_CHOICE -> {
                return isBeforeGameChoice(input);
            }
            case IN_GAME_CHOICE -> {
                return isInGameChoice(input) || isValidMoveFormat(input);
            }
            case MAP_TYPE -> {
                return  isMapType(input);
            }
            default -> {
                return false;
            }
        }

    }

    private boolean isBeforeGameChoice(String input) {
        return input.equals(BeforeGameChoice.PLAY.getValue()) ||
                input.equals(BeforeGameChoice.LOAD_GAME.getValue()) ||
                input.equals(BeforeGameChoice.SHOW_LEADERBOARD.getValue()) ||
                input.equals(BeforeGameChoice.QUIT_PROGRAM.getValue());
    }

    private boolean isInGameChoice(String input) {
        return input.equals(InGameChoice.SAVE_AND_QUIT_GAME.getValue()) ||
                input.equals(InGameChoice.QUIT_GAME.getValue());
    }

    private boolean isValidMoveFormat(String input) {
        try {
            String[] positions = input.split("->");
            if(positions.length != 2){
                return false;
            }
            char positionCharacter1 = positions[0].charAt(0);
            Integer.parseInt(positions[0].substring(1));
            char positionCharacter2 = positions[1].charAt(0);
            Integer.parseInt(positions[1].substring(1));
            if (positionCharacter1 >= 'a' &&
                    positionCharacter1 <= 'z' &&
                    positionCharacter2 >= 'a' &&
                    positionCharacter2 <= 'z') {
                return true;
            }
        } catch (Exception e) {
            return false;
        }

        return false;
    }

    private boolean isMapType(String input){
        return MapTypes.EASY.getIdString().equals(input) ||
                MapTypes.NORMAL.getIdString().equals(input) ||
                MapTypes.HARD.getIdString().equals(input) ||
                MapTypes.CHALLENGING.getIdString().equals(input);
    }
}
