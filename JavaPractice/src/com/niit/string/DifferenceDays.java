package com.niit.string;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DifferenceDays {
    public static void main(String[] args) {
//		定义一个方法，可以计算出两个日期之间相差多少天
        LocalDate now = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate oneDay = LocalDate.parse("2023-01-23", dateTimeFormatter);
        long until = oneDay.until(now, ChronoUnit.DAYS);
        System.out.println(until);
    }

}
