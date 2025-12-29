import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        int remainingPoints = maxPoints;
        List<Unit> generatedUnits = new ArrayList<>();

        int totalUnitsCreated = 0;
        final int rowsCount = 3;

        while (true) {
            Unit bestCandidate = null;
            double bestEfficiencyScore = -1.0;

            for (Unit candidate : unitList) {
                if (candidate.getCost() <= remainingPoints) {

                    double efficiencyScore =
                            (double) candidate.getBaseAttack() / candidate.getCost()
                                    + (double) candidate.getHealth() / candidate.getCost();

                    if (efficiencyScore > bestEfficiencyScore) {
                        bestEfficiencyScore = efficiencyScore;
                        bestCandidate = candidate;
                    }
                }
            }

            if (bestCandidate == null) {
                break;
            }

            Unit unitCopy = new Unit(
                    bestCandidate.getName() + " " + totalUnitsCreated,
                    bestCandidate.getUnitType(),
                    bestCandidate.getHealth(),
                    bestCandidate.getBaseAttack(),
                    bestCandidate.getCost(),
                    bestCandidate.getAttackType(),
                    bestCandidate.getAttackBonuses(),
                    bestCandidate.getDefenceBonuses(),
                    totalUnitsCreated % rowsCount,
                    totalUnitsCreated / rowsCount
            );

            generatedUnits.add(unitCopy);
            remainingPoints -= bestCandidate.getCost();
            totalUnitsCreated++;
        }

        Army resultArmy = new Army();
        resultArmy.setUnits(generatedUnits);
        resultArmy.setPoints(maxPoints - remainingPoints);

        return resultArmy;
    }
}