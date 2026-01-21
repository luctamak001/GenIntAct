//import java.util.function.Function;
//
//public class TransformerUtils {
//
//    public static <IN, OUT> OUT applyOnce(IN input, Transformer<IN, OUT> transformer) {
//        return transformer.transform(input);
//    }
//
//    public static <T> T applyTwice(T input, Function<T, T> transformer) {
//        T firstResult = transformer.apply(input);
//        T secondResult = transformer.apply(firstResult);
//        return secondResult;
//    }
//
//}
