package model;

import java.util.List;

public class ReportExcel implements Report {

    @Override
    public void export(List<String> data) {
        System.out.println("Exporting Excel report");
        for (String item : data) {
            System.out.println(item);
        }
    }
}