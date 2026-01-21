public class IntHexFormatter implements Formatter<Integer> {

    @Override
    public String format(Integer value) {
        return "0x" + Integer.toHexString(value).toUpperCase();
    }
}
