package com.mfenggg.deepseek.utils;

import java.util.concurrent.ThreadLocalRandom;

public class NickNameUtil {
    public static String generateNickName() {

        int number = ThreadLocalRandom.current().nextInt(100000, 999999);

        return "用户" + number;
    }
}
