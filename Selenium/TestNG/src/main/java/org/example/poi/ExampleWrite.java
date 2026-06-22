package org.example.poi;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExampleWrite {
    public static void main(String[] args) throws IOException {
        FileOutputStream file = new FileOutputStream("output.xlsx");
        XSSFWorkbook workbook= new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("Data");

        XSSFRow headerRow= sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Serial No");
        headerRow.createCell(1).setCellValue("Name");
        headerRow.createCell(2).setCellValue("Status");

        XSSFRow firstRow=sheet.createRow(1);
        firstRow.createCell(0).setCellValue(1);
        firstRow.createCell(1).setCellValue("Atif");
        firstRow.createCell(2).setCellValue(true);

        XSSFRow secondRow=sheet.createRow(2);
        secondRow.createCell(0).setCellValue(2);
        secondRow.createCell(1).setCellValue("John");
        secondRow.createCell(2).setCellValue(false);

        workbook.write(file);
        workbook.close();
        file.close();
    }
}
