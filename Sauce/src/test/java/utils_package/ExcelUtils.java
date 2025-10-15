package utils_package;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    public static List<String[]> getAllCredentials(String filePath) {
        List<String[]> credentials = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            // Assuming no header, so read from first row (row 0) to last
            for (Row row : sheet) {
                // Check if row has at least 2 cells (username and password)
                if (row.getPhysicalNumberOfCells() >= 2) {
                    Cell usernameCell = row.getCell(0);
                    Cell passwordCell = row.getCell(1);

                    if (usernameCell != null && passwordCell != null) {
                        String username = usernameCell.getStringCellValue();
                        String password = passwordCell.getStringCellValue();
                        credentials.add(new String[]{username, password});
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return credentials;
    }
}
