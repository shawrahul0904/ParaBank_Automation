package com.parabank.utils;

import com.aventstack.extentreports.Status;
import com.parabank.listeners.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.aventstack.extentreports.Status.*;


public class Log {

        private final Logger logger;


        public Log(Class<?> clazz) {
            this.logger = LogManager.getLogger(clazz);
        }


        public void info(String message) {
            logger.info(message);
            if (TestListener.getExtentTest() != null) {
                TestListener.getExtentTest().log(INFO, message);
            }

        }


        public void warn(String message) {
            logger.warn(message);
            if (TestListener.getExtentTest() != null) {
                TestListener.getExtentTest().log(Status.WARNING, message);
            }
        }


        public void error(String message) {
            logger.error(message);
            if (TestListener.getExtentTest() != null) {
                TestListener.getExtentTest().log(Status.FAIL, message);
            }
        }


        public void debug(String message) {
            logger.debug(message);
            if (TestListener.getExtentTest() != null) {
                TestListener.getExtentTest().log(INFO, message);
            }
        }


        public void fatal(String message) {
            logger.fatal(message);
    }

}
