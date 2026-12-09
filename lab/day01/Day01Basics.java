import java.util.*;

public class Day01Basics {

    static class BadKey {
        String id;
        BadKey(String id) { this.id = id; }
        @Override public boolean equals(Object o) {
            return o instanceof BadKey other && id.equals(other.id);
        }
    }

    static class GoodKey {
        String id;
        GoodKey(String id) { this.id = id; }
        @Override public boolean equals(Object o) {
            return o instanceof GoodKey other && id.equals(other.id);
        }
        @Override public int hashCode() { return id.hashCode(); }
    }

    public static void main(String[] args) {
        for (String s : new String[]{"a", "b", "ab", "q"}) {
            int h = s.hashCode();
            System.out.println(s + " -> hashCode " + h + " -> box " + (h % 16));
        }
        String x = new String("abc");
        String y = new String("abc");
        System.out.println("x == y      : " + (x == y));
        System.out.println("x.equals(y) : " + x.equals(y));

        Map<BadKey, String> bad = new HashMap<>();
        bad.put(new BadKey("D-1"), "deal one");
        System.out.println("BadKey  get: " + bad.get(new BadKey("D-1")));

        Map<GoodKey, String> good = new HashMap<>();
        good.put(new GoodKey("D-1"), "deal one");
        System.out.println("GoodKey get: " + good.get(new GoodKey("D-1")));
    }
}