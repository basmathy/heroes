import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    static int chebyshevDistance(Edge from, Edge to) {
        return Math.max(
                Math.abs(from.getX() - to.getX()),
                Math.abs(from.getY() - to.getY())
        );
    }

    static String positionKey(Edge edge) {
        return edge.getX() + " " + edge.getY();
    }

    static List<Edge> reconstructPath(Map<String, Edge> cameFrom, Edge currentNode) {
        List<Edge> path = new ArrayList<>();
        path.add(currentNode);

        while (cameFrom.containsKey(positionKey(currentNode))) {
            currentNode = cameFrom.get(positionKey(currentNode));
            path.add(currentNode);
        }

        Collections.reverse(path);
        return path;
    }

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        Edge startNode = new Edge(
                attackUnit.getxCoordinate(),
                attackUnit.getyCoordinate()
        );
        Edge goalNode = new Edge(
                targetUnit.getxCoordinate(),
                targetUnit.getyCoordinate()
        );

        int[][] obstacleMap = new int[27][21];
        int mapWidth = obstacleMap.length;
        int mapHeight = obstacleMap[0].length;

        for (Unit unit : existingUnitList) {
            if (unit != targetUnit) {
                obstacleMap[
                        unit.getxCoordinate()
                        ][
                        unit.getyCoordinate()
                        ] = 1;
            }
        }

        int[][] movementDirections = {
                { 1,  0}, {-1,  0}, { 0,  1}, { 0, -1},
                { 1,  1}, { 1, -1}, {-1,  1}, {-1, -1}
        };

        Map<String, Integer> costFromStart = new HashMap<>();
        Map<String, Edge> previousNode = new HashMap<>();

        PriorityQueue<Edge> openSet = new PriorityQueue<>(
                Comparator.comparingInt(
                        node -> costFromStart.get(positionKey(node))
                                + chebyshevDistance(node, goalNode)
                )
        );

        costFromStart.put(positionKey(startNode), 0);
        openSet.add(startNode);

        while (!openSet.isEmpty()) {
            Edge currentNode = openSet.poll();

            if (currentNode.getX() == goalNode.getX()
                    && currentNode.getY() == goalNode.getY()) {
                return reconstructPath(previousNode, currentNode);
            }

            int currentCost = costFromStart.get(positionKey(currentNode));

            for (int[] direction : movementDirections) {
                int nextX = currentNode.getX() + direction[0];
                int nextY = currentNode.getY() + direction[1];

                if (nextX < 0 || nextY < 0
                        || nextX >= mapWidth
                        || nextY >= mapHeight) {
                    continue;
                }

                if (obstacleMap[nextX][nextY] == 1) {
                    continue;
                }

                Edge neighborNode = new Edge(nextX, nextY);
                String neighborKey = positionKey(neighborNode);

                int tentativeCost = currentCost + 1;

                if (!costFromStart.containsKey(neighborKey)
                        || tentativeCost < costFromStart.get(neighborKey)) {

                    previousNode.put(neighborKey, currentNode);
                    costFromStart.put(neighborKey, tentativeCost);
                    openSet.add(neighborNode);
                }
            }
        }

        return new ArrayList<>();
    }
}
