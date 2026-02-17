package utilitypkg;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Xcelutility {

    // ⭐ Get number of rows in a sheet
    public static int getRowCount(String xl, String sheetName) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            if (wb.getSheet(sheetName) == null) return 0;

            return wb.getSheet(sheetName).getLastRowNum() + 1;

        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // ⭐ Get value of a specific cell as String
    public static String getCellValString(String xl, String sheetName, int rowNum, int colNum) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            if (wb.getSheet(sheetName) == null || wb.getSheet(sheetName).getRow(rowNum) == null)
                return "";

            XSSFCell cell = wb.getSheet(sheetName).getRow(rowNum).getCell(colNum);
            if (cell == null) return "";

            CellType type = cell.getCellType();
            switch (type) {
                case STRING:  return cell.getStringCellValue().trim();
                case NUMERIC: return String.valueOf(cell.getNumericCellValue());
                case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
                case FORMULA: return cell.getCellFormula();
                default: return "";
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    // ⭐ Read entire sheet into 2D Object array for TestNG DataProvider
    public static Object[][] getExcelData(String xlPath) {
        String sheetName = "Sheet1"; // default, change if needed
        int rows = getRowCount(xlPath, sheetName);
        int cols = 2; // assuming username & password columns

        Object[][] data = new Object[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = getCellValString(xlPath, sheetName, i, j);
            }
        }

        return data;
    }

    // ⭐ Optional: Flexible version with sheet name & column count
    public static Object[][] getExcelData(String xlPath, String sheetName, int cols) {
        int rows = getRowCount(xlPath, sheetName);
        Object[][] data = new Object[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = getCellValString(xlPath, sheetName, i, j);
            }
        }

        return data;
    }
}
