package api.utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "userData")
    public String[][] getUserData() throws IOException {
        String path = System.getProperty("user.dir") + "//testData//Data.xlsx";
        XLUtility xlUtility = new XLUtility(path);
        int rownum = xlUtility.getRowCount("Sheet1");
        int colnum = xlUtility.getCellCount("Sheet1", 1);
        String[][] data = new String[rownum][colnum];
        for (int i = 1; i <= rownum; i++) {
            for (int j = 0; j < colnum; j++) {
                data[i - 1][j] = xlUtility.getCellData("Sheet1", i, j);
            }
        }
        return data;
    }
    @DataProvider(name = "userNames")
    public String[][] getUSerName() throws IOException {
        String path = System.getProperty("user.dir") + "//testData//Data.xlsx";
        XLUtility xlUtility = new XLUtility(path);
        int rownum = xlUtility.getRowCount("Sheet1");
        String[][] data = new String[rownum][1];
        for (int i = 1; i <= rownum; i++) {
            data[i - 1][0] = xlUtility.getCellData("Sheet1", i, 1);  // Column 1 contains username
        }
        return data;
    }
    }