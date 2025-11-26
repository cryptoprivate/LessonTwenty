package Tasks.TaskOne;

import java.util.Arrays;
import java.util.List;

public class TaskOne {
    public static void main() {
        List<Circle> circles = Arrays.asList(
                new Circle(3, 5, 12),
                new Circle(1, -2, 4),
                new Circle(8, 8, 8),
                new Circle(5, 1, 8)
        );

        circles.sort((Circle circle1, Circle circle2) -> {
            int radiusDiff = Integer.compare(circle1.getRadius(), circle2.getRadius());
            if (radiusDiff != 0) {
                return radiusDiff;
            }
            int sum1 = circle1.getCenterX() + circle1.getCenterY();
            int sum2 = circle2.getCenterX() + circle2.getCenterY();
            return Integer.compare(sum1, sum2);
        });

        for (Circle circle: circles) {
            System.out.println(circle);
        }
    }
}
