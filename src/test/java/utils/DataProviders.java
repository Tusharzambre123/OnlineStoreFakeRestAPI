package utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

// Importing the EecelUtils class from utils package from current project directory.
import utils.ExcelUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class DataProviders {

	@DataProvider
	public Object[][] jsonDataProvider() throws IOException {
		System.out.println("DataProvider running");
		// Path to your JSON file
		String filePath = ".\\testdata\\product.json";

		// Read JSON file and map it to a List of Maps
		ObjectMapper objectMapper = new ObjectMapper();
		List<Map<String, String>> dataList = objectMapper.readValue(new File(filePath),
				new TypeReference<List<Map<String, String>>>() {
				});

		// Convert List<Map<String, String>> to Object[][]
		Object[][] dataArray = new Object[dataList.size()][];
		for (int i = 0; i < dataList.size(); i++) {
			dataArray[i] = new Object[] { dataList.get(i) };
		}

		return dataArray;
	}
	
//	@DataProvider
//	public Object[][] csvDataProvider() throws IOException {
//        // Path to the CSV file
//        String filePath = ".\\testdata\\product.csv";
//
//        // Read the CSV file and store data in a List
//        List<String[]> dataList = new ArrayList<>();
//        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
//            // Skip the first line (header)
//            br.readLine();  
//
//            String line;
//            while ((line = br.readLine()) != null) {
//                String[] data = line.split(","); // Splitting by comma
//                dataList.add(data);
//            }
//        }
//
//        // Convert List<String[]> to Object[][]
//        Object[][] dataArray = new Object[dataList.size()][];
//        for (int i = 0; i < dataList.size(); i++) {
//            dataArray[i] = dataList.get(i);
//        }
//
//        return dataArray;
//    }
	
	@DataProvider(name = "csvDataProvider")
	public Object[][] csvDataProvider() throws IOException {

	    String filePath = ".\\testdata\\product.csv";
	    List<Map<String, String>> dataList = new ArrayList<>();

	    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

	        String headerLine = br.readLine(); // first row (header)
	        String[] headers = headerLine.split(",");

	        String line;

	        while ((line = br.readLine()) != null) {

	            String[] values = line.split(",");

	            // skip invalid row
	            if (values.length != headers.length) {
	                System.out.println("Skipping invalid row: " + line);
	                continue;
	            }

	            Map<String, String> dataMap = new HashMap<>();

	            for (int i = 0; i < headers.length; i++) {
	                dataMap.put(headers[i].trim(), values[i].trim());
	            }

	            dataList.add(dataMap);
	        }
	    }

	    Object[][] dataArray = new Object[dataList.size()][1];

	    for (int i = 0; i < dataList.size(); i++) {
	        dataArray[i][0] = dataList.get(i);
	    }

	    return dataArray;
	}
	
//	@DataProvider
//	public Object[][] excelDataProvider() throws IOException {
//		String path = ".\\testdata\\product.xlsx";
//		ExcelUtils xl = new ExcelUtils(path, "Sheet1");
//
//		int rownum = xl.getRowCount();
//		int colcount = xl.getCellCount(1);
//
//		Object dataArray[][] = new Object[rownum][colcount];
//
//		for (int i = 1; i <= rownum; i++) {
//			for (int j = 0; j < colcount; j++) {
//				dataArray[i - 1][j] = xl.getCellData(i, j);
//			}
//		}
//
//		return dataArray;
//	}
	
	// below excelDataProvider() method returns Map<String,String>
	@DataProvider 
	public Object[][] excelDataProvider() throws IOException {

	    String path = ".\\testdata\\product.xlsx";
	    ExcelUtils xl = new ExcelUtils(path, "Sheet1");

	    int rownum = xl.getRowCount();
	    int colcount = xl.getCellCount(0); // header row

	    Object[][] dataArray = new Object[rownum][1]; // ONLY 1 column → Map

	    for (int i = 1; i <= rownum; i++) {

	        Map<String, String> dataMap = new HashMap<>();

	        for (int j = 0; j < colcount; j++) {

	            String key = xl.getCellData(0, j);   // header row
	            String value = xl.getCellData(i, j); // actual data

	            dataMap.put(key, value);
	        }

	        dataArray[i - 1][0] = dataMap; // store map
	    }

	    return dataArray;
	}
	
}