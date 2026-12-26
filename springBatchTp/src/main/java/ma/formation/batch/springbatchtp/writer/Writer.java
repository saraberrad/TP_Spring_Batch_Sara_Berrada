package ma.formation.batch.springbatchtp.writer;

import javax.sql.DataSource;
import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("writerConfig")
public class Writer {
    @Bean
    public JdbcBatchItemWriter<Client> writer(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Client>()
                .dataSource(dataSource)
                .sql("""
                    INSERT INTO CLIENTS (nom, prenom, email)
                    VALUES (:nom, :prenom, :email)
                    """)
                .beanMapped()
                .build();
    }
}
