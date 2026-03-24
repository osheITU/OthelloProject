public class Util {

    public static String prettyLongToString(long v) {
        return prettyLongToStringAux(String.valueOf(v));
    }
    
    private static String prettyLongToStringAux(String s) {
        int len = s.length() - 3;
        if (len <= 0) return s;

        String head = s.substring(len);
        String tail = s.substring(0, len);
        return prettyLongToStringAux(tail) + "," + head;
    }

}
