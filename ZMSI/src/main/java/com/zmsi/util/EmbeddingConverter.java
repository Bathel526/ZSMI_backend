package com.zmsi.util;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
public class EmbeddingConverter {

    public static String convertDoubleArrayToString(double[] array) {
        String result = Arrays.stream(array)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));
        log.info("convertDoubleArrayToString: {}", result);
        return result;
    }

    public static double[] convertStringToDoubleArray(String array) {
        double[] result = Arrays.stream(array.split(","))
                .mapToDouble(Double::parseDouble)
                .toArray();
        log.info("convertStringToDoubleArray: {}", Arrays.toString(result));
        return result;
    }
}
