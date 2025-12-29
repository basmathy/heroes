import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {

    private PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {

        List<Unit> playerUnits = playerArmy.getUnits();
        List<Unit> computerUnits = computerArmy.getUnits();

        playerUnits.sort(
                Comparator.comparingInt(Unit::getBaseAttack).reversed()
        );
        computerUnits.sort(
                Comparator.comparingInt(Unit::getBaseAttack).reversed()
        );

        while (!playerUnits.isEmpty() && !computerUnits.isEmpty()) {

            int playerUnitIndex = 0;
            int computerUnitIndex = 0;
            boolean isPlayerTurn = true;

            int totalTurns = playerUnits.size() + computerUnits.size();

            for (int turn = 0; turn < totalTurns; turn++) {

                if (isPlayerTurn && playerUnitIndex < playerUnits.size()) {
                    Unit attackingUnit = playerUnits.get(playerUnitIndex);
                    playerUnitIndex++;

                    if (attackingUnit.isAlive()) {
                        Unit targetUnit = attackingUnit.getProgram().attack();
                        printBattleLog.printBattleLog(attackingUnit, targetUnit);
                    }
                }
                else if (!isPlayerTurn && computerUnitIndex < computerUnits.size()) {
                    Unit attackingUnit = computerUnits.get(computerUnitIndex);
                    computerUnitIndex++;

                    if (attackingUnit.isAlive()) {
                        Unit targetUnit = attackingUnit.getProgram().attack();
                        printBattleLog.printBattleLog(attackingUnit, targetUnit);
                    }
                }

                isPlayerTurn = !isPlayerTurn;
            }

            List<Unit> fallenPlayerUnits = new ArrayList<>();
            for (Unit unit : playerUnits) {
                if (!unit.isAlive()) {
                    fallenPlayerUnits.add(unit);
                }
            }
            playerUnits.removeAll(fallenPlayerUnits);

            List<Unit> fallenComputerUnits = new ArrayList<>();
            for (Unit unit : computerUnits) {
                if (!unit.isAlive()) {
                    fallenComputerUnits.add(unit);
                }
            }
            computerUnits.removeAll(fallenComputerUnits);
        }
    }
}
