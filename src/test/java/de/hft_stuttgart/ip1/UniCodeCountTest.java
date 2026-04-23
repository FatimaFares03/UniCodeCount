package de.hft_stuttgart.ip1;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Timeout(200)
@ExtendWith({TestResultLoggerExtension.class})
@TestMethodOrder(OrderAnnotation.class)
public class UniCodeCountTest {
    ResourceBundle resources = ResourceBundle.getBundle(UniCodeCountTest.class.getName(), Locale.ROOT);
    String text1 = resources.getString("Text1");
    String norm1 = resources.getString("Norm1");
    String unnorm1 = resources.getString("Unnorm1");
    String text2 = resources.getString("Text2");
    String norm2 = resources.getString("Norm2");
    String unnorm2 = resources.getString("Unnorm2");

    record Result(char k, int v){};

    @Test
    @TestValue(2)
    @Order(1)
    void getNormalizedEntries1() {
        List<Map.Entry<Character, Integer>> list = UniCodeCount.getNormalizedEntries(text1);
        List<Result> resultList = list.stream().map((x)->new Result(x.getKey(), x.getValue())).collect(Collectors.toList());
        Gson gson = new Gson();
        String json = gson.toJson(resultList);
        assertEquals(norm1, json);
    }

    @Test
    @TestValue(2)
    @Order(2)
    void getUnnormalizedEntries1() {
        List<Map.Entry<Character, Integer>> list = UniCodeCount.getUnnormalizedEntries(text1);
        List<Result> resultList = list.stream().map((x)->new Result(x.getKey(), x.getValue())).collect(Collectors.toList());
        Gson gson = new Gson();
        String json = gson.toJson(resultList);
        assertEquals(unnorm1, json);
    }

    @Test
    @TestValue(2)
    @Order(3)
    void getNormalizedEntries2() {
        List<Map.Entry<Character, Integer>> list = UniCodeCount.getNormalizedEntries(text2);
        List<Result> resultList = list.stream().map((x)->new Result(x.getKey(), x.getValue())).collect(Collectors.toList());
        Gson gson = new Gson();
        String json = gson.toJson(resultList);
        System.out.println(json);
        System.out.println(norm2);
        assertEquals(norm2, json);
    }

    @Test
    @TestValue(2)
    @Order(4)
    void getUnnormalizedEntries2() {
        List<Map.Entry<Character, Integer>> list = UniCodeCount.getUnnormalizedEntries(text2);
        List<Result> resultList = list.stream().map((x)->new Result(x.getKey(), x.getValue())).collect(Collectors.toList());
        Gson gson = new Gson();
        String json = gson.toJson(resultList);
        System.out.println(json);
        System.out.println(unnorm2);
        assertEquals(unnorm2, json);
    }
}
