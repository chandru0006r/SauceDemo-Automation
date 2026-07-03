package utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static Object[][] getExcelData(String filePath, String sheetName) {

        List<Object[]> dataList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getLastRowNum() + 1;
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            DataFormatter formatter = new DataFormatter();
            FormulaEvaluator evaluator =
                    workbook.getCreationHelper().createFormulaEvaluator();

            for (int i = 1; i < rowCount; i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String firstCell = formatter.formatCellValue(
                        row.getCell(
                                0,
                                Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));

                if (firstCell.trim().isEmpty()) {
                    continue;
                }

                Object[] rowData = new Object[colCount];

                for (int j = 0; j < colCount; j++) {

                    Cell cell = row.getCell(
                            j,
                            Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

                    rowData[j] =
                            formatter.formatCellValue(cell, evaluator);
                }

                dataList.add(rowData);
            }

            System.out.println("Total Test Records = " + dataList.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return dataList.toArray(new Object[0][]);
    }
}