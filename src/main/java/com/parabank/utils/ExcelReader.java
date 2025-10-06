package com.parabank.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;

public class ExcelReader {
    private static Workbook workbook;

    public static void setExcelFile(String path, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(new File(path));
            workbook = WorkbookFactory.create(fis);
            workbook.setSheetName(0, sheetName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getCellData(String sheetName, int rowNum, int colNum) {
        try {
            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);
            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);
        } catch (Exception e) {
            return "";
        }
    }

    public static int getRowCount(String sheetName) {
        return workbook.getSheet(sheetName).getLastRowNum();
    }
    public static int getColumnCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(0);
        return row.getLastCellNum();
    }

}
