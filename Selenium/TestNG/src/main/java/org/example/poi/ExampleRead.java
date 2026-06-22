package org.example.poi;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExampleRead {
    public static void main(String[] args) throws IOException {
        System.out.println(readSheet("test.xlsx","git"));
    }
    public static List<Map<String, String>> readSheet(String filePath, String sheetName) throws IOException {
        List<Map<String, String>> rowsDetail= new ArrayList<>();

        try(FileInputStream fis= new FileInputStream(filePath);
            XSSFWorkbook workbook= new XSSFWorkbook(fis);
        ){
            XSSFSheet sheet= workbook.getSheet(sheetName);
            if(sheet==null) throw new IllegalArgumentException("Sheet not found");

            XSSFRow headerRow= sheet.getRow(0);
            int noOfRows= sheet.getLastRowNum();
            int noOfCols= headerRow.getLastCellNum();
            List<String> header= new ArrayList<>();
            for(int c=0; c<noOfCols;c++){
                XSSFCell cell= headerRow.getCell(c);
                header.add(cell.getStringCellValue());
            }

            for(int i=1; i<=sheet.getLastRowNum();i++){
                XSSFRow row= sheet.getRow(i);
                if(row==null) continue;

                Map<String,String> rowData= new HashMap<>();
                for(int c=0; c<header.size();c++){
                    XSSFCell cell= row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
//                    rowData.put(header.get(c),cell.getStringCellValue());

                    switch (cell.getCellType()){
                        case STRING:
                            System.out.print("STRING");
                            break;
                        case BOOLEAN:
                            System.out.print("BOOLEAN");
                            break;
                        case NUMERIC:
                            System.out.print("NUMERIC");
                            break;
                    }
                }
                System.out.println(" ");
                rowsDetail.add(rowData);
            }
        }
        return rowsDetail;
    }
}
