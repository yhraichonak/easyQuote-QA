package com.amag.easyquote.at.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ExcelHelper {

    public static File replaceStringInFile(File sourceFile, File updatedFile, String searchString, String targetString) {
        try {
            FileInputStream file = new FileInputStream(sourceFile);
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet firsSheet = workbook.getSheetAt(0);
            workbook.createSheet("One more sheet");
            for (int i = 0; i < firsSheet.getPhysicalNumberOfRows(); i++) {
                XSSFRow testRow = firsSheet.getRow(i);
                for (int j = 0; j < testRow.getPhysicalNumberOfCells(); j++) {
                    XSSFCell testCell = testRow.getCell(j);
                    if (testCell.getCellType().equals(CellType.STRING)) {
                        if (testCell.getStringCellValue().contains(searchString)) {
                            testCell.setCellValue(testCell.getStringCellValue().replace(searchString, targetString));
                        }
                    }
                }

            }
            FileOutputStream outputStream = new FileOutputStream(updatedFile);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            return updatedFile;
        } catch (Throwable t) {
            throw new RuntimeException("Error on attempt to update file " + t);
        }
    }

}
