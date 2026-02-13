package com.fish.feelit.exception;

/** <h1>已弃用异常HasBeenGivenUpException</h1>
 * （类、方法 etc.）已弃用自定义异常类
 **/
@Deprecated
public class HasBeenGivenUpException extends Exception {
        /**<h4>构造函数</h4>
         *
         * @param message 异常消息
         */
        public HasBeenGivenUpException(String message) {
                super(message);
        }
}

