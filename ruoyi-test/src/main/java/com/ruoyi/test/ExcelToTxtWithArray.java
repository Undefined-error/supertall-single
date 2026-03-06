package com.ruoyi.test;

import org.apache.poi.ss.usermodel.*;
        import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.*;
        import java.util.ArrayList;
import java.util.List;

public class TxtToExcelConverter {

    public static void main(String[] args) {
        String excelFilePath = "C:\\Users\\123\\Desktop\\新建文件夹\\1.xlsx"; // 输入Excel文件路径
        String txtFilePath = "C:\\Users\\123\\Desktop\\新建文件夹\\1.txt";   // 输出TXT文件路径

        try {
            long startTime = System.currentTimeMillis();
            convertExcelToTxt(excelFilePath, txtFilePath);
            long endTime = System.currentTimeMillis();

            System.out.println("转换完成！耗时：" + (endTime - startTime) + " 毫秒");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void convertExcelToTxt(String excelFilePath, String txtFilePath) throws IOException {
        // 读取Excel文件
        List<String[]> allData = readExcelFile(excelFilePath);

        // 写入TXT文件
        writeToTxtFile(allData, txtFilePath);
    }

    private static List<String[]> readExcelFile(String filePath) throws IOException {
        List<String[]> data = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // 读取第一个工作表

            System.out.println("开始读取Excel数据，总行数：" + sheet.getLastRowNum());

            int batchSize = 10000; // 每处理10000行输出一次进度
            int processedRows = 0;

            for (Row row : sheet) {
                List<String> rowData = new ArrayList<>();

                // 读取每一行的所有单元格
                for (Cell cell : row) {
                    rowData.add(getCellValueAsString(cell));
                }

                data.add(rowData.toArray(new String[0]));
                processedRows++;

                // 进度显示
                if (processedRows % batchSize == 0) {
                    System.out.println("已处理 " + processedRows + " 行数据");
                }
            }

            System.out.println("Excel数据读取完成，共 " + processedRows + " 行");
        }

        return data;
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // 避免科学计数法，直接返回数字
                    double numericValue = cell.getNumericCellValue();
                    if (numericValue == (long) numericValue) {
                        return String.valueOf((long) numericValue);
                    } else {
                        return String.valueOf(numericValue);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue();
                } catch (Exception e) {
                    try {
                        return String.valueOf(cell.getNumericCellValue());
                    } catch (Exception ex) {
                        return cell.getCellFormula();
                    }
                }
            default:
                return "";
        }
    }

    private static void writeToTxtFile(List<String[]> data, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            System.out.println("开始写入TXT文件...");

            int batchSize = 10000;
            int writtenRows = 0;

            for (String[] row : data) {
                // 构建 [value1,value2,value3,...] 格式
                StringBuilder sb = new StringBuilder();
                sb.append("[");

                for (int i = 0; i < row.length; i++) {
                    sb.append(row[i]);
                    if (i < row.length - 1) {
                        sb.append(",");
                    }
                }

                sb.append("]");
                writer.write(sb.toString());
                writer.newLine();

                writtenRows++;

                // 进度显示
                if (writtenRows % batchSize == 0) {
                    System.out.println("已写入 " + writtenRows + " 行数据");
                }
            }

            System.out.println("TXT文件写入完成，共 " + writtenRows + " 行");
        }
    }
}