package com.shpp.p2p.cs.vyevtushenko.assignment4;

import com.shpp.cs.a.console.TextProgram;

public class Problem3 extends TextProgram {
    public void run() {
        while (true) {
            String digits = readLine("Enter a numeric string: ");

            if (digits.length() == 0) {
                break;
            }

            println(addCommasToNumericString(digits));
        }
    }

    private String addCommasToNumericString(String digits) {
        String result = "";

        for (int i = 0; i < digits.length(); i++) {
            if (i > 0 && (digits.length() - i) % 3 == 0) {
                result += ",";
            }

            result += digits.charAt(i);
        }

        return result;
    }
}
