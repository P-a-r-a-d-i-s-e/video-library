package com.sololevelingdev.web.util;

import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;

import java.net.URI;

@UtilityClass
public class UrlPath {

    public static final String LOCALE = "/locale";
    public static final String HOMEPAGE = "/homepage";
    public static final String REGISTRATION = "/registration";
    public static final String LOGIN = "/login";
    public  static final String MOVIES = "/movies";
    public  static final String ADMIN = "/admin";
    public  static final String LOGOUT = "/logout";

    @SneakyThrows
    public static String updateUrl(String url, String paramName, String paramValue) {
        var uri = new URI(url);
//        var baseUrl = url.split("\\?")[0];
        var baseUrl = uri.getScheme() + "://" + uri.getHost() + (uri.getPort() != -1 ? ":" + uri.getPort() : "") + uri.getPath();

        var query = uri.getQuery();
        var newQuery = new StringBuilder();
        if(query != null) {
            String[] params = query.split("&");
            for (String param : params) {
                if (!param.startsWith(paramName + "=")) {
                    newQuery.append(param).append("&");
                }
            }
        }

        return baseUrl + "?" + newQuery + paramName + "=" + paramValue;
    }
}