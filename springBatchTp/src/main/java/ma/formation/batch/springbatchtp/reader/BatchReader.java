package ma.formation.batch.springbatchtp.reader;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class BatchReader {
    @Bean
    public FlatFileItemReader<Client> reader() {
        System.out.println("Début lecture");
        return new FlatFileItemReaderBuilder<Client>()
                .name("clientReader")
                .resource(new ClassPathResource("clients.csv"))
                .encoding("UTF-8")
                .delimited()
                .names("nom", "prenom", "email")
                .targetType(Client.class)
                .build();
    }
}
