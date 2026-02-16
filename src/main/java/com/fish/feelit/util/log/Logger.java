package com.fish.feelit.util.log;

import org.joml.Vector2d;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * <h1>日志类</h1>
 * 打印<b>日志</b>调{@link #info(String msg)}、{@link #warning(String msg)}、{@link #error(String)}
 * 打印<b>变量值</b>调{@link #printParamValue(String paramName, Object ParamValue)}
 */
public class Logger {
        private static final SimpleDateFormat printDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

        /**
         * 调用{@link #info(String msg)}打印所传入形参的值<br>
         * --- </br>
         * 打印模板：[<u>time</u>}] [INFO] Parameter <u>paramName</u> is <u>ParamValue</u> <br>
         * ---</br>
         * 暂不支持:<b>自动对齐</b>
         *
         * @param paramName 形参名
         * @param paramValue 传入形参(支持null, {@link Boolean}, {@link Integer}, {@link Float}, {@link Double},{@link String} )
         */
        public void printParamValue(String paramName,Object paramValue) {
                if (paramValue == null) {
                        this.info("Parameter " + paramName + " is null");
                }
                if (paramValue instanceof Boolean) {
                        this.info("Parameter " + paramName + " is " + paramValue);
                }
                if (paramValue instanceof Integer) {
                        this.info("Parameter " + paramName + " is " + paramValue);
                }
                if (paramValue instanceof Float) {
                        this.info("Parameter " + paramName + " is " + paramValue);
                }
                if (paramValue instanceof Double) {
                        this.info("Parameter " + paramName + " is " + paramValue);
                }
                if (paramValue instanceof String) {
                        this.info("Parameter " + paramName + " is " + paramValue);
                }
                if (paramValue instanceof Long) {
                        this.info("Parameter " + paramName + " is " + paramValue);
                }
                if (paramValue instanceof Vector2d) {
                        this.info("Parameter " + paramName + " is (" + ((Vector2d) paramValue).x + "," + ((Vector2d) paramValue).y + ")");
                }
        }

        private String getTime() {
                Calendar calendar = Calendar.getInstance();
                return printDateFormat.format(calendar.getTime());
        }

        public void info(String msg) {
                System.out.println("[" + getTime() +"]" + " " + "[INFO]" + msg);
        }

        public void warning(String msg) {
                System.out.println("[" + getTime() +"]" + " " + "[WARNING]" + msg);
        }

        public void error(String msg) {
                System.out.println("[" + getTime() +"]" + " " + "[ERROR]" + msg);
        }
}