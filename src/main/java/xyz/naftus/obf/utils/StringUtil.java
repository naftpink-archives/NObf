package xyz.naftus.obf.utils;

import org.apache.commons.lang3.RandomUtils;

import java.util.Random;
import java.util.stream.IntStream;

public class StringUtil {
    private static final String[] javaKeywords = new String[]
            {
                    "do", "if", "for", "int", "new", "try", "true", "byte", "case", "enum", "char", "else", "null", "goto", "long", "this", "void", "false", "break", "catch", "class", "const", "final", "float", "short", "super", "throw", "while", "double", "import", "native", "public", "return", "static", "switch", "throws", "boolean", "default", "extends", "finally", "package", "private", "abstract", "continue", "strictfp", "volatile", "interface", "protected", "transient", "@interface", "implements", "instanceof", "synchronized"
            };

    public static String generate(int length) {
        StringBuilder strBuilder = new StringBuilder();
        IntStream.range(0, length).forEach(i -> {
            strBuilder.append(javaKeywords[new Random().nextInt(javaKeywords.length)]);
            if (length > 1) {
                strBuilder.append(" ");
                if (RandomUtils.nextInt(0, 6) == 0) {
                    strBuilder.append(addUselessChar());
                }
            }
        });
        return strBuilder.toString();
    }

    public static String generateNewLineString(int length) {
        StringBuilder strBuilder = new StringBuilder();
        IntStream.range(0, length).forEach(i -> strBuilder.append("\n"));
        return strBuilder.toString();
    }

    public static String generateSpaceString(int length) {
        StringBuilder strBuilder = new StringBuilder();
        IntStream.range(0, length).forEach(i -> strBuilder.append(" "));
        return strBuilder.toString();
    }

    private static String addUselessChar() {
        StringBuilder strBuilder = new StringBuilder();
        switch (RandomUtils.nextInt(0, 7)) {
            case 0:
                strBuilder.append("\n");
                break;
            case 1:
                strBuilder.append("\"");
                break;
            case 2:
                strBuilder.append("'");
                break;
            case 3:
                strBuilder.append("/*");
                break;
            case 4:
                strBuilder.append("\\*");
                break;
            case 5:
                strBuilder.append("//");
                break;
            case 6:
                strBuilder.append(" ");
                break;
        }
        return strBuilder.toString();
    }
}
