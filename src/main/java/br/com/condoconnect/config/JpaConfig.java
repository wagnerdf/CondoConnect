package br.com.condoconnect.config;

import java.util.Properties;

import javax.sql.DataSource;

import jakarta.persistence.EntityManagerFactory;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuração da integração entre Spring, JPA e Hibernate.
 *
 * Esta classe centraliza as configurações necessárias para utilizar
 * o Hibernate como provedor JPA, incluindo a criação do EntityManagerFactory
 * e o gerenciamento de transações.
 *
 * @author CondoConnect
 * @version 1.0
 */
@Configuration
@EnableTransactionManagement
public class JpaConfig {

	/**
     * Configura e disponibiliza o EntityManagerFactory.
     *
     * Define a fonte de dados, o pacote onde estarão as entidades
     * JPA e as propriedades específicas do Hibernate.
     *
     * @param dataSource fonte de dados utilizada para conexão com o banco
     * @return configuração do EntityManagerFactory
     */
    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            DataSource dataSource) {

        LocalContainerEntityManagerFactoryBean factory =
                new LocalContainerEntityManagerFactoryBean();

        factory.setDataSource(dataSource);

        factory.setPackagesToScan("br.com.condoconnect.model");

        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Properties properties = new Properties();

        properties.put("hibernate.dialect",
                "org.hibernate.dialect.PostgreSQLDialect");

        properties.put("hibernate.show_sql", "true");

        properties.put("hibernate.format_sql", "true");

        properties.put("hibernate.hbm2ddl.auto", "update");

        factory.setJpaProperties(properties);

        return factory;
    }


    /**
     * Configura o gerenciador de transações da aplicação.
     *
     * Permite que o Spring controle as transações realizadas
     * por meio do JPA e do Hibernate.
     *
     * @param entityManagerFactory fábrica de gerenciadores JPA
     * @return gerenciador de transações JPA
     */
    @Bean
    public PlatformTransactionManager transactionManager(
            EntityManagerFactory entityManagerFactory) {

        return new JpaTransactionManager(entityManagerFactory);
    }
}