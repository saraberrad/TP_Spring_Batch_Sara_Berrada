package ma.formation.batch.springbatchtp.processor;

import java.util.Locale;
import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class ClientProcessor implements ItemProcessor<Client, Client> {
    @Override
    public Client process(Client client) {
        client.setNom(client.getNom().toUpperCase(Locale.ROOT));
        client.setPrenom(client.getPrenom().toUpperCase(Locale.ROOT));
        return client;
    }
}
