enum Direction { NORTH, SOUTH, EAST, WEST }

public class TestEnumIteration {
    public static void main(String[] args) {
        for (Direction dir : Direction.values()) {
            System.out.println(dir);
        }
    }
}
