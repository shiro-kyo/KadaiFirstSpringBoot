package com.techacademy;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Calendar;

@RestController
public class KadaiFirstController {

    // URL例: http://localhost:8080/dayofweek/20191231
    @GetMapping("/dayofweek/{date}")
    public String dispDayOfWeek(@PathVariable String date) {

        // ② substring() で年・月・日を取り出す
        int year = Integer.parseInt(date.substring(0, 4));  // "2019" → 2019
        int month = Integer.parseInt(date.substring(4, 6)); // "12"   → 12
        int day = Integer.parseInt(date.substring(6, 8));   // "31"   → 31

        // ③ Calendar を使って年月日を設定
        Calendar cal = Calendar.getInstance();
        cal.setLenient(false); // 不正な日付を検出（例: 20190230）
        cal.set(year, month - 1, day); // monthは0始まりなので -1

        // ④ 曜日を取得（1=日曜, 2=月曜, ..., 7=土曜）
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

        // ⑤ 曜日番号→英語表記へ変換
        String[] weekNames = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        String weekday = weekNames[dayOfWeek - 1];

        // ⑥ 結果を返す（画面に表示）
        return weekday;
    }

    @GetMapping("/plus/{val1}/{val2}")
    public String calcPlus(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 + val2;
        return "計算結果：" + res;
    }

    @GetMapping("/minus/{val1}/{val2}")
    public String calcMinus(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 - val2;
        return "計算結果：" + res;
    }

    @GetMapping("/times/{val1}/{val2}")
    public String calcTimes(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 * val2;
        return "計算結果：" + res;
    }

    @GetMapping("/divide/{val1}/{val2}")
    public String calcDivide(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 / val2;
        return "計算結果：" + res;
    }
}