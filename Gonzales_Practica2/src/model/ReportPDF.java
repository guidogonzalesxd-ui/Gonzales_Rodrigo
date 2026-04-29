package model;

import java.util.List;

public class ReportPDF implements Report {

    @Override
    public void export(List<String> data) {
        System.out.println("Exporting PDF report");
        for (String item : data) {
            System.out.println(item);
        }
    }
}