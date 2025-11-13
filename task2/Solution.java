import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Solution {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("Использование: java Solution <ellipse_file> <points_file>");
            return;
        }

        String[] ellipseData = Files.readAllLines(Paths.get(args[0])).get(0).split(" ");
        double centerX = Double.parseDouble(ellipseData[0]);
        double centerY = Double.parseDouble(ellipseData[1]);
        double radX = Double.parseDouble(ellipseData[2]);
        double radY = Double.parseDouble(ellipseData[3]);

        List<String> pointsData = Files.readAllLines(Paths.get(args[1]));

        for (String pointLine : pointsData) {
            String[] coords = pointLine.split(" ");
            double x = Double.parseDouble(coords[0]);
            double y = Double.parseDouble(coords[1]);

            double normalizedDistance = Math.pow(x - centerX, 2) / Math.pow(radX, 2) + Math.pow(y - centerY, 2) / Math.pow(radY, 2);

            if (Math.abs(normalizedDistance - 1.0) < 1e-9) {
                System.out.println(0);
            } else if (normalizedDistance < 1.0) {
                System.out.println(1);
            } else {
                System.out.println(2);
            }
        }
    }
}