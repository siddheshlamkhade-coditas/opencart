package utilities;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtility {

    public FileInputStream fi;
    public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;

    String path;

    // Constructor
    public ExcelUtility(String path) {
        this.path = path;
    }

    //  Get Row Count
    public int getRowCount(String sheetName) throws IOException {
        fi = new FileInputStream(path);   //Step 1: Load file
        workbook = new XSSFWorkbook(fi);  //Step 2: Create Workbook
        sheet = workbook.getSheet(sheetName); //Step 3: Get Sheet
        if (sheet == null) {
            if (workbook.getNumberOfSheets() == 0) {
                workbook.close();
                fi.close();
                throw new IllegalStateException("Excel workbook has no sheets: " + path);
            }
            sheet = workbook.getSheetAt(0);
        }

        int rowCount = sheet.getLastRowNum();//Step 4: Get No of rows

        workbook.close();
        fi.close();

        return rowCount;
    }

    // Get Cell Count
    public int getCellCount(String sheetName, int rownum) throws IOException {
        fi = new FileInputStream(path);//Step 1: Load file
        workbook = new XSSFWorkbook(fi);//Step 2: Create Workbook
        sheet = workbook.getSheet(sheetName);//Step 3: Get Sheet
        if (sheet == null) {
            if (workbook.getNumberOfSheets() == 0) {
                workbook.close();
                fi.close();
                throw new IllegalStateException("Excel workbook has no sheets: " + path);
            }
            sheet = workbook.getSheetAt(0);
        }

        row = sheet.getRow(rownum);
        if (row == null) {
            workbook.close();
            fi.close();
            throw new IllegalStateException("Row " + rownum + " does not exist in sheet '" + sheet.getSheetName() + "'");
        }
        int cellCount = row.getLastCellNum(); //Step 5: Get No of Cells

        workbook.close();
        fi.close();

        return cellCount;
    }

    // Get Cell Data ( Important for TestNG DataProvider )
    public String getCellData(String sheetName, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(path);//Step 1: Load file
        workbook = new XSSFWorkbook(fi);//Step 2: Create Workbook
        sheet = workbook.getSheet(sheetName);//Step 3: Get Sheet
        if (sheet == null) {
            if (workbook.getNumberOfSheets() == 0) {
                workbook.close();
                fi.close();
                throw new IllegalStateException("Excel workbook has no sheets: " + path);
            }
            sheet = workbook.getSheetAt(0);
        }

        row = sheet.getRow(rownum);//Step 4: Get No of rows
        if (row == null) {
            workbook.close();
            fi.close();
            return "";
        }
        cell = row.getCell(colnum);//Step 5: Get No of Cells

        String data;
        try {
            DataFormatter formatter = new DataFormatter();
            data = formatter.formatCellValue(cell);
        } catch (Exception e) {
            data = "";
        }

        workbook.close();
        fi.close();

        return data;
    }

    // Set Cell Data
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException {

        File xlfile = new File(path);

        if (!xlfile.exists()) {
            workbook = new XSSFWorkbook();
            fo = new FileOutputStream(path);
            workbook.write(fo);
            fo.close();
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        if (workbook.getSheetIndex(sheetName) == -1)
            workbook.createSheet(sheetName);

        sheet = workbook.getSheet(sheetName);

        if (sheet.getRow(rownum) == null)
            sheet.createRow(rownum);

        row = sheet.getRow(rownum);

        cell = row.createCell(colnum);
        cell.setCellValue(data);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }

    // Fill Cell Green (Pass Case)
    public void fillGreenColor(String sheetName, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);

        style = workbook.createCellStyle();
        style.setFillForegroundColor(org.apache.poi.ss.usermodel.IndexedColors.GREEN.getIndex());
        style.setFillPattern(org.apache.poi.ss.usermodel.FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }

    //  Fill Cell Red (Fail Case)
    public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);

        style = workbook.createCellStyle();
        style.setFillForegroundColor(org.apache.poi.ss.usermodel.IndexedColors.RED.getIndex());
        style.setFillPattern(org.apache.poi.ss.usermodel.FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }
}
