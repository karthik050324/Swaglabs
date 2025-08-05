package testcases;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Exceltestcases {

    public static List<String[]> getLoginData(String filePath) throws Exception {
        List<String[]> data = new ArrayList<>();
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        for (int i = 0; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row != null && row.getCell(0) != null && row.getCell(1) != null) {
                String username = row.getCell(0).toString();
                String password = row.getCell(1).toString();
                data.add(new String[]{username, password});
            }
        }

        workbook.close();
        return data;
    }
}
