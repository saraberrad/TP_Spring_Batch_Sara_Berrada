package ma.formation.batch.springbatchtp.statistiques;

import ma.formation.batch.springbatchtp.dao.ClientRepository;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@Component
public class StatisticsTasklet implements Tasklet {
    private final ClientRepository clientRepository;

    public StatisticsTasklet(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) {
        long totalClients = clientRepository.count();
        chunkContext.getStepContext().getStepExecution().getJobExecution()
                .getExecutionContext().putLong("totalClients", totalClients);
        System.out.println("Nombre total clients : " + totalClients);
        return RepeatStatus.FINISHED;
    }
}
