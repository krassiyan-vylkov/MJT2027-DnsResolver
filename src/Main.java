public class Main {
    public static void main(String[] args) {
        // simple chain: www.fmi.bg -> fmi.uni-sofia.bg -> uni-sofia.bg
        check(new String[]{"www.fmi.bg", "fmi.uni-sofia.bg"},
                new String[]{"fmi.uni-sofia.bg", "uni-sofia.bg"},
                "www.fmi.bg", "uni-sofia.bg");

        // start is not in from, so it is already the end
        check(new String[]{"a"}, new String[]{"b"}, "x", "x");

        // empty tables
        check(new String[]{}, new String[]{}, "x", "x");

        // chains with odd and even number of steps
        check(new String[]{"a", "b"}, new String[]{"b", "c"}, "a", "c");
        check(new String[]{"a", "b", "c"}, new String[]{"b", "c", "d"}, "a", "d");

        // start in the middle of a chain
        check(new String[]{"a", "b", "c"}, new String[]{"b", "c", "d"}, "c", "d");

        // self-loop
        check(new String[]{"a"}, new String[]{"a"}, "a", null);

        // two-node loop
        check(new String[]{"a", "b"}, new String[]{"b", "a"}, "a", null);

        // loop that does not include start: blog.me -> cdn.me -> cache.me -> cdn.me
        check(new String[]{"blog.me", "cdn.me", "cache.me"},
                new String[]{"cdn.me", "cache.me", "cdn.me"},
                "blog.me", null);

        // loop that includes start: moodle.bg -> login.moodle.bg -> moodle.bg
        check(new String[]{"moodle.bg", "login.moodle.bg"},
                new String[]{"login.moodle.bg", "moodle.bg"},
                "moodle.bg", null);

        // duplicate in from: the first occurrence wins (a -> b, not a -> c)
        check(new String[]{"a", "a", "b"},
                new String[]{"b", "c", "c"},
                "a", "c");

        // duplicate in from, first occurrence leads into a loop
        check(new String[]{"a", "a", "b"},
                new String[]{"b", "x", "a"},
                "a", null);

        // longer chain
        check(new String[]{"h1", "h2", "h3", "h4", "h5"},
                new String[]{"h2", "h3", "h4", "h5", "h6"},
                "h1", "h6");
    }

    static void check(String[] from, String[] to, String start, String expected) {
        String actual = DnsResolver.resolve(from, to, start);

        boolean ok = (expected == null) ? (actual == null) : expected.equals(actual);

        System.out.println((ok ? "OK   " : "FAIL ")
                + "start=" + start
                + " expected=" + expected
                + " actual=" + actual);
    }
}