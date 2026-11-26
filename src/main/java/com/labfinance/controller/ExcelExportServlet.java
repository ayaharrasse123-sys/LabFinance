package com.labfinance.controller;

import com.labfinance.model.Project;
import com.labfinance.model.Expense;
import com.labfinance.service.ProjectService;
import com.labfinance.service.ExpenseService;

import jakarta.inject.Inject;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.math.BigDecimal;


public class ExcelExportServlet extends HttpServlet {

    @Inject
    private ProjectService projectService;

    @Inject
    private ExpenseService expenseService;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {

        try (Workbook workbook = new XSSFWorkbook()) {

            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            font.setColor(IndexedColors.WHITE.getIndex());

            headerStyle.setFont(font);
            headerStyle.setFillForegroundColor(
                IndexedColors.DARK_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle moneyStyle = workbook.createCellStyle();
            moneyStyle.setDataFormat(
                workbook.createDataFormat().getFormat("#,##0.00"));

            Sheet summary = workbook.createSheet("Budget Summary");

            createHeader(summary, headerStyle,
                "Project", "Budget (EUR)",
                "Expenses (EUR)", "Remaining (EUR)");

            int rowIndex = 1;

            for (Project project : projectService.findAll()) {

                BigDecimal spent =
                    expenseService.getTotalExpenses(project.getId());

                Row row = summary.createRow(rowIndex++);

                row.createCell(0).setCellValue(project.getName());

                money(row, 1, project.getBudget(), moneyStyle);
                money(row, 2, spent, moneyStyle);
                money(row, 3,
                    project.getBudget().subtract(spent), moneyStyle);
            }

            for (int i = 0; i < 4; i++) {
                summary.autoSizeColumn(i);
            }

            Sheet transactions =
                workbook.createSheet("Transactions");

            createHeader(transactions, headerStyle,
                "Description", "Project", "Amount (EUR)",
                "Category", "Date");

            rowIndex = 1;

            for (Expense expense : expenseService.findAll()) {

                Row row = transactions.createRow(rowIndex++);

                row.createCell(0).setCellValue(expense.getDescription());
                row.createCell(1).setCellValue(expense.getProject().getName());

                money(row, 2, expense.getAmount(), moneyStyle);

                row.createCell(3).setCellValue(expense.getCategory());
                row.createCell(4).setCellValue(
                    expense.getExpenseDate().toString());
            }

            for (int i = 0; i < 5; i++) {
                transactions.autoSizeColumn(i);
            }

            response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

            response.setHeader("Content-Disposition",
                "attachment; filename=LabFinance_Report.xlsx");

            workbook.write(response.getOutputStream());
        }
    }

    private void createHeader(Sheet sheet, CellStyle style,
                              String... titles) {

        Row row = sheet.createRow(0);

        for (int i = 0; i < titles.length; i++) {
            Cell cell = row.createCell(i);
            cell.setCellValue(titles[i]);
            cell.setCellStyle(style);
        }
    }

    private void money(Row row, int column,
                       BigDecimal value, CellStyle style) {

        Cell cell = row.createCell(column);
        cell.setCellValue(value.doubleValue());
        cell.setCellStyle(style);
    }
}

