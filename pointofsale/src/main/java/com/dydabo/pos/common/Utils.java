/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.pos.common;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class Utils {

    public static String POSTDATA = "postdata";

    public static Map<String, String> parseFullUrl(HttpServletRequest req) throws UnsupportedEncodingException, IOException {
        String pathAfterContext = req.getRequestURI().substring(
                req.getContextPath().length() + req.getServletPath().length() + 1);

        Map<String, String> res = new HashMap<>();

        int count = 0;

        for (String val : pathAfterContext.split("/")) {
            res.put(count + "", URLDecoder.decode(val, "UTF-8"));
            count++;
        }
        String query = req.getQueryString();
        if (query != null) {
            for (String val : query.split("&")) {
                String[] keyVal = val.split("=");
                res.put(URLDecoder.decode(keyVal[0], "UTF-8"), URLDecoder.decode(keyVal[1], "UTF-8"));
            }
        }

        StringBuilder sb = new StringBuilder();

        BufferedReader buffReader = req.getReader();
        if (buffReader != null) {
            String nextLine = buffReader.readLine();
            while (nextLine != null) {
                sb.append(nextLine);
                nextLine = buffReader.readLine();
            }
        }
        res.put(POSTDATA, URLDecoder.decode(sb.toString(), "UTF-8"));

        return res;
    }
}
