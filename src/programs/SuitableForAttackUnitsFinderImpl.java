import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();

        List<List<Unit>> battlefieldGrid = new ArrayList<>();
        for (int rowIndex = 0; rowIndex < 3; rowIndex++) {
            List<Unit> row = new ArrayList<>();
            for (int columnIndex = 0; columnIndex < 21; columnIndex++) {
                row.add(null);
            }
            battlefieldGrid.add(row);
        }

        for (List<Unit> unitRow : unitsByRow) {
            for (Unit unit : unitRow) {
                int gridX = unit.getxCoordinate();
                int gridY = unit.getyCoordinate();

                if (!isLeftArmyTarget) {
                    gridX -= 24;
                }

                battlefieldGrid.get(gridX).set(gridY, unit);
            }
        }

        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 21; y++) {

                Unit currentUnit = battlefieldGrid.get(x).get(y);
                if (currentUnit == null) {
                    continue;
                }

                if (isLeftArmyTarget) {
                    if (x == 2) suitableUnits.add(currentUnit);
                    else if (battlefieldGrid.get(x + 1).get(y) == null) {
                        suitableUnits.add(currentUnit);
                    }
                }
                else {
                    if (x == 0) suitableUnits.add(currentUnit);
                    else if (battlefieldGrid.get(x - 1).get(y) == null) {
                        suitableUnits.add(currentUnit);
                    }
                }
            }
        }

        return suitableUnits;
    }
}
