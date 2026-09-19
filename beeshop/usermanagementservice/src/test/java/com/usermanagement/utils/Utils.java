package com.usermanagement.utils;

public class Utils {

    public static final String postJsonBodyUser="{\n" +
            "    \"id\": 0,\n" +
            "        \"firstName\": \"Ana\",\n" +
            "        \"lastName\": \"Pop\",\n" +
            "        \"userEmail\": \"client@gmail.com\",\n" +
            "        \"userPassword\": 12345,\n" +
            "        \"roles\": [\n" +
            "            {\n" +
            "                \"id\": 0,\n" +
            "                \"roleName\": \"ROLE_CLIENT\"\n" +
            "            }\n" +
            "        ]\n" +
            "    }";

    public static final String putJsonBodyUser="{\n" +
            "    \"id\": 0,\n" +
            "        \"firstName\": \"Ana-Maria\",\n" +
            "        \"lastName\": \"Pop\",\n" +
            "        \"userEmail\": \"beekeeper@gmail.com\",\n" +
            "        \"userPassword\": 12345,\n" +
            "        \"roles\": [\n" +
            "            {\n" +
            "                \"id\": 0,\n" +
            "                \"roleName\": \"ROLE_BEEKEEPER\"\n" +
            "            }\n" +
            "        ]\n" +
            "    }";

    public static final String putJsonBodyRole = "{\n" +
            "        \"id\": 0,\n" +
            "        \"roleName\": \"ROLE_BEEKEEPER\"\n" +
            "    }";

    public static final String postJsonBodyRole = "{\n" +
            "        \"roleName\": \"ROLE_CLIENT\"\n" +
            "    }";
}
