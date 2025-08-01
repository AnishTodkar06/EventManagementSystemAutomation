package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;

public class ExcelReader {

    public static String getCellValue(String filePath, String sheetName, int rowNum, int colNum) {
        String value = "";

        try (FileInputStream file = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) return "";
            Row row = sheet.getRow(rowNum);
            if (row == null) return "";
            Cell cell = row.getCell(colNum);
            if (cell == null) return "";

            DataFormatter formatter = new DataFormatter();
            value = formatter.formatCellValue(cell);

        } catch (IOException e) {
            System.out.println("Excel Read Error: " + e.getMessage());
        }

        return value.trim();
    }
}
