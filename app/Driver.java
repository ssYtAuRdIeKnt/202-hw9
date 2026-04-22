package sdt202.hw9.app;

import sdt202.hw9.impl.BSTSymbolTable;

public class Driver {
    public static void main(String[] args) {
        BSTSymbolTable<String, Integer> st = new BSTSymbolTable<>();

        st.put("E", 5);
        st.put("A", 1);
        st.put("S", 19);
        st.put("Y", 25);
        st.put("Q", 17);
        st.put("U", 21);
        st.put("I", 9);
        st.put("O", 15);
        st.put("N", 14);

        System.out.println("Part 1. Basic operations");
        System.out.println("size = " + st.size());
        System.out.println("min = " + st.min());
        System.out.println("max = " + st.max());
        System.out.println("get(S) = " + st.get("S"));
        System.out.println("contains(Q) = " + st.contains("Q"));
        System.out.println("keys = " + join(st.keys()));
        System.out.println();

        System.out.println("Part 2. Ordered operations");
        System.out.println("floor(P) = " + st.floor("P"));
        System.out.println("ceiling(P) = " + st.ceiling("P"));
        System.out.println("rank(S) = " + st.rank("S"));
        System.out.println("select(3) = " + st.select(3));
        System.out.println("size(E, U) = " + st.size("E", "U"));
        st.deleteMin();
        st.deleteMax();
        System.out.println("after deleteMin/deleteMax = " + join(st.keys()));
    }

    private static String join(Iterable<String> keys) {
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(key);
        }
        return sb.toString();
    }
}
