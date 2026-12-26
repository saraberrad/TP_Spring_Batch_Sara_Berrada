package ma.formation.batch.springbatchtp;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;
import ma.formation.batch.springbatchtp.dao.ClientRepository;
import ma.formation.batch.springbatchtp.model.Client;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, properties = {
        "spring.datasource.url=jdbc:h2:mem:batchtest",
        "app.report.path=target/test-rapport-clients.pdf"
})
class SpringBatchTpApplicationTest {
    @Autowired
    ClientRepository clientRepository;
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Test
    void importeLesClientsEtGenereLeRapport() throws Exception {
        assertThat(clientRepository.count()).isEqualTo(3);
        assertThat(clientRepository.findAll()).extracting(Client::getNom)
                .containsExactlyInAnyOrder("MOHAMMED", "RACHID", "NOUR");
        assertThat(clientRepository.findAll()).extracting(Client::getPrenom)
                .containsExactlyInAnyOrder("MOHAMMED", "RACHID", "NOUR");
        assertThat(jdbcTemplate.queryForList("SELECT STATUS FROM BATCH_JOB_EXECUTION", String.class))
                .containsExactly("COMPLETED");
        assertThat(jdbcTemplate.queryForList("SELECT STATUS FROM BATCH_STEP_EXECUTION", String.class))
                .containsExactly("COMPLETED", "COMPLETED", "COMPLETED");
        PdfReader pdf = new PdfReader("target/test-rapport-clients.pdf");
        try {
            assertThat(PdfTextExtractor.getTextFromPage(pdf, 1))
                    .contains("Nombre total de clients : 3");
        } finally {
            pdf.close();
        }
    }
}
