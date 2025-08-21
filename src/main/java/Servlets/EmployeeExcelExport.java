package Servlets;

import DAO.EmployeeDAO;
import Model.Employee2;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class EmployeeExcelExport extends HttpServlet {
    private final EmployeeDAO dao = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Workbook wb = new XSSFWorkbook()) {

            createSheet(wb, "By Name", dao.getAllSorted("empFirstName"));
            createSheet(wb, "By ID", dao.getAllSorted("empId"));
            createSheet(wb, "By Age", dao.getAllSortedByAge());

            resp.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            resp.setHeader("Content-Disposition", "attachment; filename=\"EmployeeData.xlsx\"");
            try (OutputStream out = resp.getOutputStream()) {
                wb.write(out);
            }
        }
    }

    private void createSheet(Workbook wb, String sheetName, List<Employee2> list) {
        Sheet sheet = wb.createSheet(sheetName);
        String[] cols = {"empId", "empFirstName", "empLastName", "empAge", "empDOB", "empSal", "empLocation"};
        Row header = sheet.createRow(0);

        for (int i = 0; i < cols.length; i++) {
            header.createCell(i).setCellValue(cols[i]);
        }

        int rowIdx = 1;
        for (Employee2 e : list) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(e.getEmpId());
            row.createCell(1).setCellValue(e.getEmpFirstName());
            row.createCell(2).setCellValue(e.getEmpLastName());
            row.createCell(3).setCellValue(e.getEmpAge());
            row.createCell(4).setCellValue(e.getEmpDOB());
            row.createCell(5).setCellValue(e.getEmpSal());
            row.createCell(6).setCellValue(e.getEmpLocation());
        }
        for (int i = 0; i < cols.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }
}
