public class Solution {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.err.println("Использование: java Solution <n1> <m1> <n2> <m2>");
            return;
        }

        int n1 = Integer.parseInt(args[0]);
        int m1 = Integer.parseInt(args[1]);
        int n2 = Integer.parseInt(args[2]);
        int m2 = Integer.parseInt(args[3]);

        String path1 = buildPath(n1, m1);
        String path2 = buildPath(n2, m2);

        System.out.print(path1 + path2);
    }

    private static String buildPath(int n, int m) {
        if (n == 0 || m == 0) return "";
        StringBuilder resultPath = new StringBuilder();
        int currentPos = 1;
        do {
            resultPath.append(currentPos);
            currentPos = 1 + (currentPos + m - 2) % n;
        } while (currentPos != 1);
        return resultPath.toString();
    }
}