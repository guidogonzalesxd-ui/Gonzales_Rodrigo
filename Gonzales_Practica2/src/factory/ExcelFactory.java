package factory;

import model.Report;
import model.ReportExcel;

public class ExcelFactory extends ReportFactory{
    @Override
    public Report createReport() {
        return new ReportExcel();
    }
}
