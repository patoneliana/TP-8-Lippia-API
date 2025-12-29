package services;

import com.crowdar.api.rest.MethodsService;

public  class Services extends MethodsService {

    public static ThreadLocal<String> X_API_KEY = new ThreadLocal<>();
    public static ThreadLocal<String> WORKSPACE_ID = new ThreadLocal<>();
    public static final ThreadLocal<String> PROJECT_NAME = new ThreadLocal<>();
    public static final ThreadLocal<String> PROJECT_ID = new ThreadLocal<>();
    public static final ThreadLocal<String> AMOUNT = new ThreadLocal<>();
    public static final ThreadLocal<String> CURRENCY = new ThreadLocal<>();

    /*
    public static final ThreadLocal<String> ID_CLIENTE = new ThreadLocal<>();
    public static final ThreadLocal<String> TIME_START = new ThreadLocal<>();
    public static final ThreadLocal<String> TIME_END = new ThreadLocal<>();
    public static final ThreadLocal<String> TIME_DESCRIPTION = new ThreadLocal<>();
    public static final ThreadLocal<String> ID_TIME_ENTRIES = new ThreadLocal<>();
    */

}
