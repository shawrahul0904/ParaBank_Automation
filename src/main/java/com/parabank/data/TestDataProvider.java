package com.parabank.data;

import org.testng.annotations.DataProvider;
import com.parabank.utils.ExcelReader;

public class TestDataProvider {

    @DataProvider(name = "LoginData")
    public static Object[][] getLoginData() {
        ExcelReader.setExcelFile("src/main/resources/testdata.xlsx", "Login");
        int rowCount = ExcelReader.getRowCount("Login");

        Object[][] data = new Object[rowCount][2];
        for (int i = 1; i <= rowCount; i++) {
            data[i - 1][0] = ExcelReader.getCellData("Login", i, 0); // username
            data[i - 1][1] = ExcelReader.getCellData("Login", i, 1); // password
        }
        return data;
    }


    @DataProvider(name = "RegistrationData")
    public static Object[][] getRegistrationData() {
        String path = "src/main/resources/testdata.xlsx";
        ExcelReader.setExcelFile(path,"Registration");

        int rowCount = ExcelReader.getRowCount("Registration");
        Object[][] data = new Object[rowCount][10];

        for (int i = 1; i <= rowCount; i++) {
            data[i - 1][0] = ExcelReader.getCellData("Registration", i, 0); // firstName
            data[i - 1][1] = ExcelReader.getCellData("Registration", i, 1); // lastName
            data[i - 1][2] = ExcelReader.getCellData("Registration", i, 2); // address
            data[i - 1][3] = ExcelReader.getCellData("Registration", i, 3); // city
            data[i - 1][4] = ExcelReader.getCellData("Registration", i, 4); // state
            data[i - 1][5] = ExcelReader.getCellData("Registration", i, 5); // zip
            data[i - 1][6] = ExcelReader.getCellData("Registration", i, 6); // phone
            data[i - 1][7] = ExcelReader.getCellData("Registration", i, 7); // ssn
            data[i - 1][8] = ExcelReader.getCellData("Registration", i, 8); // username
            data[i - 1][9] = ExcelReader.getCellData("Registration", i, 9); // password
        }
        return data;
    }


    @DataProvider(name = "ForgotLoginData")
    public static Object[][] getForgotLoginData() {
        String path = "src/main/resources/testdata.xlsx";
        ExcelReader.setExcelFile(path,"ForgotLogin");

        int rowCount = ExcelReader.getRowCount("ForgotLogin");
        int colCount = ExcelReader.getColumnCount("ForgotLogin");

        Object[][] data = new Object[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = ExcelReader.getCellData("ForgotLogin", i, j);
            }
        }
        return data;
    }


    @DataProvider(name = "BillPayData")
    public static Object[][] getBillPayData() {
        String path = "src/main/resources/testdata.xlsx";
        ExcelReader.setExcelFile(path,"BillPay");

        int rowCount = ExcelReader.getRowCount("BillPay");
        int colCount = ExcelReader.getColumnCount("BillPay");

        Object[][] data = new Object[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = ExcelReader.getCellData("BillPay", i, j);
            }
        }
        return data;
    }


}
