package com.hrms.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hrms.utils.LoggerUtil;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class DataProviderUtil {
    private static final String TEST_DATA_DIR = "src/test/resources/testdata/";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    // JSON Data Provider
    public static Object[][] getJsonData(String fileName, String dataType) {
        try {
            String filePath = TEST_DATA_DIR + fileName;
            JsonNode rootNode = objectMapper.readTree(new File(filePath));
            JsonNode dataArray = rootNode.get(dataType);
            
            if (dataArray == null || !dataArray.isArray()) {
                LoggerUtil.error("Data type '" + dataType + "' not found or not an array in file: " + fileName);
                return new Object[0][0];
            }
            
            int size = dataArray.size();
            Object[][] data = new Object[size][1];
            
            for (int i = 0; i < size; i++) {
                JsonNode dataNode = dataArray.get(i);
                Map<String, String> dataMap = new HashMap<>();
                
                dataNode.fields().forEachRemaining(entry -> {
                    dataMap.put(entry.getKey(), entry.getValue().asText());
                });
                
                data[i][0] = dataMap;
            }
            
            LoggerUtil.info("Loaded " + size + " records from JSON file: " + fileName);
            return data;
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to read JSON file: " + fileName + ", Error: " + e.getMessage());
            return new Object[0][0];
        }
    }

    // Excel Data Provider
    public static Object[][] getExcelData(String fileName, String sheetName) {
        try {
            String filePath = TEST_DATA_DIR + fileName;
            FileInputStream fileInputStream = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheet(sheetName);
            
            if (sheet == null) {
                LoggerUtil.error("Sheet '" + sheetName + "' not found in file: " + fileName);
                return new Object[0][0];
            }
            
            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();
            
            Object[][] data = new Object[rowCount][colCount];
            
            for (int i = 1; i <= rowCount; i++) { // Skip header row
                Row row = sheet.getRow(i);
                if (row != null) {
                    for (int j = 0; j < colCount; j++) {
                        Cell cell = row.getCell(j);
                        if (cell != null) {
                            switch (cell.getCellType()) {
                                case STRING:
                                    data[i-1][j] = cell.getStringCellValue();
                                    break;
                                case NUMERIC:
                                    if (DateUtil.isCellDateFormatted(cell)) {
                                        data[i-1][j] = cell.getDateCellValue().toString();
                                    } else {
                                        data[i-1][j] = String.valueOf((int) cell.getNumericCellValue());
                                    }
                                    break;
                                case BOOLEAN:
                                    data[i-1][j] = String.valueOf(cell.getBooleanCellValue());
                                    break;
                                default:
                                    data[i-1][j] = "";
                            }
                        } else {
                            data[i-1][j] = "";
                        }
                    }
                }
            }
            
            workbook.close();
            fileInputStream.close();
            
            LoggerUtil.info("Loaded " + rowCount + " records from Excel file: " + fileName);
            return data;
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to read Excel file: " + fileName + ", Error: " + e.getMessage());
            return new Object[0][0];
        }
    }

    // Properties Data Provider
    public static Map<String, String> getPropertiesData(String fileName) {
        Map<String, String> data = new HashMap<>();
        try {
            String filePath = TEST_DATA_DIR + fileName;
            Properties properties = new Properties();
            properties.load(new FileInputStream(filePath));
            
            for (String key : properties.stringPropertyNames()) {
                data.put(key, properties.getProperty(key));
            }
            
            LoggerUtil.info("Loaded " + data.size() + " properties from file: " + fileName);
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to read properties file: " + fileName + ", Error: " + e.getMessage());
        }
        
        return data;
    }

    // CSV Data Provider (simple implementation)
    public static Object[][] getCsvData(String fileName) {
        try {
            String filePath = TEST_DATA_DIR + fileName;
            List<String[]> dataList = new ArrayList<>();
            
            Scanner scanner = new Scanner(new File(filePath));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.trim().isEmpty()) {
                    dataList.add(line.split(","));
                }
            }
            scanner.close();
            
            Object[][] data = new Object[dataList.size()][];
            for (int i = 0; i < dataList.size(); i++) {
                data[i] = dataList.get(i);
            }
            
            LoggerUtil.info("Loaded " + dataList.size() + " records from CSV file: " + fileName);
            return data;
            
        } catch (IOException e) {
            LoggerUtil.error("Failed to read CSV file: " + fileName + ", Error: " + e.getMessage());
            return new Object[0][0];
        }
    }

    // Get test data by key
    public static String getTestData(String key) {
        return ConfigReader.getProperty(key);
    }

    // Get test data with default value
    public static String getTestData(String key, String defaultValue) {
        return ConfigReader.getProperty(key, defaultValue);
    }

    // Generate random test data
    public static String generateRandomEmail() {
        return "testuser" + System.currentTimeMillis() + "@example.com";
    }

    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        
        return sb.toString();
    }

    public static String generateRandomNumber(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10));
        }
        
        return sb.toString();
    }
}
