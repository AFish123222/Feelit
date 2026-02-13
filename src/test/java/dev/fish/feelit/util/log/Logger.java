package dev.fish.feelit.util.log;

import com.fish.feelit.gameobject.phyobj.Particle;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * 日志类
 */
public class Logger {
        private static final SimpleDateFormat printDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

        /**
         * 调用{@link #info(String msg)}打印所传入形参的值<br>
         * <p>
         * 打印模板：[<u>time</u>}] [INFO] Parameter <u>paramName</u> is <u>ParamValue</u> <br>
         * <p>
         * 暂时不支持自动对齐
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