package model;

import java.util.List;

public class ReportCSV implements Report {

    @Override
    public void export(List<String> data) {
        System.out.println("Exporting CSV report");
        for (String item : data) {
            System.out.println(item);
        }
    }
}