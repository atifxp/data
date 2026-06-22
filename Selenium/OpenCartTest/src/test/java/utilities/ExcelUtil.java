package utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtil {
    private static final String DEFAULT_FILE_PATH =System.getProperty("user.dir") + "/src/test/resources/testdata/" + "OpenCart_TestData.xlsx";
    private static FileInputStream fis;
    private static FileOutputStream fos;
    private static XSSFWorkbook wb;
    private static XSSFSheet sheet;
    private static XSSFRow row;
    private static XSSFCell cell;
    private static DataFormatter formatter= new DataFormatter();

    private ExcelUtil(){}

    static {
        try {
            fis= new FileInputStream(DEFAULT_FILE_PATH);
            wb= new XSSFWorkbook(fis);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load workbook: " + DEFAULT_FILE_PATH, e);
        }
    }

    public static Object[][] getSheetData(String sheetName){
        sheet=wb.getSheet(sheetName);
        int noOfRows = sheet.getLastRowNum() + 1;
        int noOfCols= sheet.getRow(0).getLastCellNum();

        Object[][] data= new Object[noOfRows-1][noOfCols];

        for(int i=1;i<noOfRows;i++){
            row=sheet.getRow(i);
            for(int j=0;j<noOfCols;j++){
                cell=row.getCell(j);
                data[i-1][j]=formatter.formatCellValue(cell);
            }
        }
        return data;
    }

    public static void close() {
        try {
            wb.close();
        } catch (IOException ignored) {}
    }
}
