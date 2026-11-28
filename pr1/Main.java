package pr1;

public class Main {
    public static void main(String[] args) {

    MovablePoint point =
            new MovablePoint(10, 10, 2, 3);

    point.moveRight();
    point.moveUp();

    System.out.println(point);

    MovableCircle circle =
            new MovableCircle(5, 5, 1, 1, 10);

    circle.moveRight();

    System.out.println(circle);

    MovableRectangle rectangle =
            new MovableRectangle(0, 0, 10, 10, 2, 2);

    rectangle.moveDown();

    System.out.println(rectangle);
    System.out.println("Проверка скорости: " +
            rectangle.speedTest());
}
}
