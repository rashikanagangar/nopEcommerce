package utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private String filePath;

    public ExcelUtil(String filePath) {
        this.filePath = filePath;
    }

    public List<String[]> getSheetData(String sheetName) {
        List<String[]> data = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook wb = new XSSFWorkbook(fis)) {
            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) return data;
            int rows = sheet.getPhysicalNumberOfRows();
            for (int i = 1; i < rows; i++) { // skip header
                Row row = sheet.getRow(i);
                if (row == null) continue;
                int cells = row.getPhysicalNumberOfCells();
                String[] rowData = new String[cells];
                for (int c = 0; c < cells; c++) {
                    Cell cell = row.getCell(c);
                    rowData[c] = cell == null ? "" : cell.toString();
                }
                data.add(rowData);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    // helper for simple single-column product list
    public List<String> getColumn(String sheetName, int columnIndex) {
        List<String> col = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook wb = new XSSFWorkbook(fis)) {
            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) return col;
            int rows = sheet.getPhysicalNumberOfRows();
            for (int i = 1; i < rows; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                Cell cell = row.getCell(columnIndex);
                if (cell != null) col.add(cell.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return col;
    }
}
