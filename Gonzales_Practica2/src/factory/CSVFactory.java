package factory;

import model.Report;
import model.ReportCSV;

public class CSVFactory extends ReportFactory{
    @Override
    public Report createReport() {
        return new ReportCSV();
    }
}
