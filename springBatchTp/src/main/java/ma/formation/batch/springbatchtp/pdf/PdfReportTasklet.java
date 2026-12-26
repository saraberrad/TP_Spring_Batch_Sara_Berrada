package ma.formation.batch.springbatchtp.pdf;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PdfReportTasklet implements Tasklet {
    private final Path reportPath;

    public PdfReportTasklet(@Value("${app.report.path:rapport-clients.pdf}") String reportPath) {
        this.reportPath = Path.of(reportPath).toAbsolutePath().normalize();
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        long totalClients = chunkContext.getStepContext().getStepExecution().getJobExecution()
                .getExecutionContext().getLong("totalClients");

        Files.createDirectories(reportPath.getParent());
        try (OutputStream output = Files.newOutputStream(reportPath)) {
            Document document = new Document();
            PdfWriter.getInstance(document, output);
            document.open();
            try {
                document.add(new Paragraph("RAPPORT D'IMPORT"));
                document.add(new Paragraph("----------------------"));
                document.add(new Paragraph("Nombre total de clients : " + totalClients));
            } finally {
                document.close();
            }
        }
        System.out.println("Rapport PDF généré : " + reportPath);
        return RepeatStatus.FINISHED;
    }
}
