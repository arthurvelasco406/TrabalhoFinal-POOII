package br.org.churcherp.churcherpbeta;

import br.org.churcherp.churcherpbeta.dao.MembroDAO;
import br.org.churcherp.churcherpbeta.dao.MembroMinisterioDAO;
import br.org.churcherp.churcherpbeta.dao.MinisterioDAO;
import br.org.churcherp.churcherpbeta.service.MembroService;
import br.org.churcherp.churcherpbeta.service.MinisterioService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigBean {

    @Bean
    public MembroDAO membroDao(){
        return MembroDAO.getInstance();
    }

    @Bean
    public MinisterioDAO ministerioDAO(){
        return MinisterioDAO.getInstance();
    }

    @Bean
    public MembroMinisterioDAO membroMinisterioDAO(){
        return MembroMinisterioDAO.getInstance();
    }

    @Bean
    public MembroService membroService(){
        return new MembroService(membroDao(), membroMinisterioDAO());
    }

    @Bean
    public MinisterioService ministerioService(){
        return new MinisterioService(ministerioDAO(), membroService(), membroDao(), membroMinisterioDAO());
    }
}
