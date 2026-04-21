package org.example.domain;

import java.util.*;

/**
 * Класс, для поиска пути между двумя позициями.
 * <p>
 * Класс реализует алгоритм BFS.
 *
 * @author Noahreyn
 */
public class MazeFindPath {

    private MazeFindPath() {}

    private static class Point{
        int y;
        int x;

        Point(int y, int x){
            this.y = y;
            this.x = x;

        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return y == point.y && x == point.x;
        }

        @Override
        public int hashCode() {
            return Objects.hash(y, x);
        }

    }

    /**
     * Метод поиска кратчайшего пути.
     * <p>
     * Реализует алгоритм BFS для поиска пути между двумя точками в лабиринте.
     *
     * @param matrix лабиринт (true — стена, false — проход)
     * @param y1 стартовая строка
     * @param x1 стартовая колонка
     * @param y2 конечная строка
     * @param x2 конечная колонка
     *
     * @return Map&lt;Integer, int[]&gt; путь (шаг → координаты {y, x})
     *
     * <pre>
     * Map&lt;Integer, int[]&gt; path = findPath(maze, 0, 0, 24, 24);
     * </pre>
     *
     * @throws NullPointerException если matrix == null
     */
    public static Map<Integer, int[]> findPath(boolean[][] matrix, int y1, int x1, int y2, int x2){
        Objects.requireNonNull(matrix, "matrix cannot be null");

        Point start = new Point(y1 * 2 + 1, x1 * 2 + 1);
        Point end = new Point(y2 * 2 + 1, x2 * 2 + 1);

        if (!isValidCell(matrix.length, matrix[0].length, start) ||
                !isValidCell(matrix.length, matrix[0].length, end) ||
                !isValidCellSpecial(start) ||
                !isValidCellSpecial(end)){
            return new LinkedHashMap<Integer, int[]>();
        }

        if (start.equals(end)){
            Map<Integer, int[]> path = new LinkedHashMap<>();
            path.put(0, new int[] {start.y, start.x});
            return path;
        }

        Queue<Point> queueToVisit = new ArrayDeque<>();
        Map<Point, Point> parent = new HashMap<>();
        Map<Point, Integer> stepPath = new HashMap<>();

        queueToVisit.offer(start);
        parent.put(start, null);
        stepPath.put(start, 0);

        List<Point> newNeighbors;


        while(!queueToVisit.isEmpty()){
            start = queueToVisit.poll();

            if(start.equals(end)){
                return reconstructPath(parent, stepPath, end);
            }

            newNeighbors = getNeighbors(matrix, start);
            for (Point point : newNeighbors){
                if (!parent.containsKey(point)){
                    queueToVisit.offer(point);
                    parent.put(point, start);
                    stepPath.put(point, stepPath.get(start) + 1);
                }
            }
        }
        return new LinkedHashMap<>();
    }

    /**
     * Проверяет, находится ли ячейка в пределах матрицы.
     *
     * @param rows количество строк
     * @param columns количество столбцов
     * @param point координата точки
     * @return true если точка внутри матрицы, иначе false
     *
     * <pre>
     * boolean ok = isValidCell(10, 10, point);
     * </pre>
     */
    private static boolean isValidCell(int rows, int columns, Point point){
        return point.y > 0 && point.y < rows && point.x > 0 && point.x < columns;
    }

    /**
     * Проверяет, является ли точка проходной клеткой лабиринта.
     *
     * @param point координата
     * @return true если это клетка прохода (а не стена)
     */
    private static boolean isValidCellSpecial(Point point){
        return point.y % 2 == 1 && point.x % 2 == 1;
    }

    /**
     * Возвращает список соседних клеток, доступных для перехода.
     *
     * @param matrix лабиринт
     * @param pointMain текущая клетка
     * @return список соседних точек
     *
     * <pre>
     * List&lt;Point&gt; list = getNeighbors(matrix, point);
     * </pre>
     */
    private static List<Point> getNeighbors(boolean[][] matrix, Point pointMain){
        List<Point> pointList = new ArrayList<>();
        if (isNeighbors(matrix, pointMain, new Point(pointMain.y - 2, pointMain.x))){
            pointList.add(new Point(pointMain.y - 2, pointMain.x));
        }
        if (isNeighbors(matrix, pointMain, new Point(pointMain.y + 2, pointMain.x))){
            pointList.add(new Point(pointMain.y + 2, pointMain.x));
        }
        if (isNeighbors(matrix, pointMain, new Point(pointMain.y, pointMain.x - 2))){
            pointList.add(new Point(pointMain.y, pointMain.x - 2));
        }
        if (isNeighbors(matrix, pointMain, new Point(pointMain.y, pointMain.x + 2))){
            pointList.add(new Point(pointMain.y, pointMain.x + 2));
        }
        return pointList;
    }

    /**
     * Проверяет, можно ли перейти из одной клетки в соседнюю (нет стены между ними).
     *
     * @param matrix лабиринт
     * @param pointMain текущая клетка
     * @param pointNeighbor соседняя клетка
     * @return true если между клетками есть проход, иначе false
     */
    private static boolean isNeighbors(boolean[][] matrix, Point pointMain, Point pointNeighbor){
        if (isValidCell(matrix.length, matrix[0].length, pointNeighbor) && isValidCellSpecial(pointNeighbor) &&
                (pointNeighbor.y == pointMain.y || pointNeighbor.x == pointMain.x)){
            if (pointNeighbor.y < pointMain.y) {
                return !matrix[pointNeighbor.y + 1][pointNeighbor.x];
            } else if (pointNeighbor.x < pointMain.x){
                return !matrix[pointNeighbor.y][pointNeighbor.x + 1];
            } else if (pointNeighbor.y > pointMain.y){
                return !matrix[pointNeighbor.y - 1][pointNeighbor.x];
            } else if (pointNeighbor.x > pointMain.x){
                return !matrix[pointNeighbor.y][pointNeighbor.x - 1];
            }
        }
        return false;
    }

    /**
     * Восстанавливает путь из BFS данных.
     *
     * @param parent дерево предков
     * @param stepNumber номера шагов
     * @param end конечная точка
     * @return Map&lt;Integer, int[]&gt; путь (шаг → координаты)
     */
    private static Map<Integer, int[]> reconstructPath(Map<Point, Point> parent, Map<Point, Integer> stepNumber, Point end){
        Map<Integer, int[]> path = new LinkedHashMap<>();

        Point current = end;

        while(current != null){
            path.put(stepNumber.get(current), new int[]{current.y, current.x});
            current = parent.get(current);
        }

        Map<Integer, int[]> reversedPath = new LinkedHashMap<>();
        List<Integer> steps = new ArrayList<>(path.keySet());
        Collections.reverse(steps);

        for (int i = 0; i < steps.size(); i++){
            reversedPath.put(i, path.get(steps.get(i)));
        }
        return reversedPath;
    }
}
