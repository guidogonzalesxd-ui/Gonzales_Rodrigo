package app;

import factory.*;
import model.Report;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter format (pdf, excel, csv): ");
        String format = sc.nextLine().toLowerCase();

        ReportFactory factory;

        switch (format) {
            case "pdf":
                factory = new PDFFactory();
                break;
            case "excel":
                factory = new ExcelFactory();
                break;
            case "csv":
                factory = new CSVFactory();
                break;
            default:
                System.out.println("Invalid format");
                return;
        }

        Report report = factory.createReport();
        List<String> data = Arrays.asList(
                "Sale 1 - S/ 10",
                "Sale 2 - S/ 20",
                "Sale 3 - S/ 25 "
        );
        report.export(data);
    }
}