package rush.hour.config;

import rush.hour.model.ExitVO;
import rush.hour.model.MapVO;
import rush.hour.model.Orientation;
import rush.hour.model.VehicleVO;

import java.util.List;

public final class GameConfig {
    private static class Holder {
        private static final GameConfig INSTANCE = new GameConfig();
    }

    private final int numberOfRows = 6;
    private final int numberOfColumns = 12;
    private final int wallSize = 2;
    /*
     ##############
     #.hH.v......v#
     #....v.v.hhHV#
     #.pP.V.V.....E
     X.....v.v.aA.#
     #vhhH.V.v....#
     #V......V.hH.#
     ##############
    */
    private final MapVO baseMap =MapVO.builder()
            .withNumberOfRows(8)
            .withNumberOfColumns(14)
            .withHeroCarPlayer(VehicleVO.builder()
                    .withHorizontalPosition(3)
                    .withVerticalPosition(3)
                    .withVehicleLength(2)
                    .withOrientation(Orientation.HORIZONTAL)
                    .build())
            .withExitPlayer(ExitVO.builder()
                    .withHorizontalPosition(13)
                    .withVerticalPosition(3)
                    .build())
            .withHeroCarAI(VehicleVO.builder()
                    .withHorizontalPosition(11)
                    .withVerticalPosition(4)
                    .withVehicleLength(2)
                    .withOrientation(Orientation.HORIZONTAL)
                    .build())
            .withExitAI(ExitVO.builder()
                    .withHorizontalPosition(0)
                    .withVerticalPosition(4)
                    .build())
            .withObstacles(List.of(
                    VehicleVO.builder()
                            .withHorizontalPosition(3)
                            .withVerticalPosition(1)
                            .withVehicleLength(2)
                            .withOrientation(Orientation.HORIZONTAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(11)
                            .withVerticalPosition(2)
                            .withVehicleLength(3)
                            .withOrientation(Orientation.HORIZONTAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(12)
                            .withVerticalPosition(2)
                            .withVehicleLength(2)
                            .withOrientation(Orientation.VERTICAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(5)
                            .withVerticalPosition(3)
                            .withVehicleLength(3)
                            .withOrientation(Orientation.VERTICAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(7)
                            .withVerticalPosition(3)
                            .withVehicleLength(2)
                            .withOrientation(Orientation.VERTICAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(4)
                            .withVerticalPosition(5)
                            .withVehicleLength(3)
                            .withOrientation(Orientation.HORIZONTAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(6)
                            .withVerticalPosition(5)
                            .withVehicleLength(2)
                            .withOrientation(Orientation.VERTICAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(1)
                            .withVerticalPosition(6)
                            .withVehicleLength(2)
                            .withOrientation(Orientation.VERTICAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(8)
                            .withVerticalPosition(6)
                            .withVehicleLength(3)
                            .withOrientation(Orientation.VERTICAL)
                            .build(),
                    VehicleVO.builder()
                            .withHorizontalPosition(11)
                            .withVerticalPosition(6)
                            .withVehicleLength(2)
                            .withOrientation(Orientation.HORIZONTAL)
                            .build()
            ))
            .build();

    private GameConfig() {

    }

    public static GameConfig getInstance() {
        return Holder.INSTANCE;
    }

    public int getNumberOfRows() {
        return numberOfRows;
    }

    public int getNumberOfColumns() {
        return numberOfColumns;
    }

    public int getWallSize() {
        return wallSize;
    }

    public MapVO getBaseMap() {
        return baseMap;
    }
}
