package factory;

import model.Report;
import model.ReportPDF;

public class PDFFactory  extends ReportFactory{
    @Override
    public Report createReport() {
        return new ReportPDF();
    }
}
