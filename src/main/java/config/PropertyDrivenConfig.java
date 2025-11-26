package config;

import dao.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@PropertySource("classpath:app.properties")
@Profile("!dev & !prod & !file & !api")  // Actif seulement si aucun profil n'est activé
public class PropertyDrivenConfig {

    @Value("${dao.target:dao}")
    private String target;

    // Bean principal "dao" sélectionné selon la propriété
    // Ce bean remplace/alias les beans avec profils quand aucun profil n'est actif
    @Bean(name = "dao")
    @Primary
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectedDao() {
        // Créer une map des candidats (instances directes pour éviter les conflits avec les beans @Profile)
        Map<String, IDao> candidates = new HashMap<>();
        candidates.put("dao", new DaoImpl());
        candidates.put("dao2", new DaoImpl2());
        candidates.put("daoFile", new DaoFile());
        candidates.put("daoApi", new DaoApi());

        IDao bean = candidates.get(target);
        if (bean == null) {
            throw new IllegalArgumentException("Implémentation inconnue: " + target + " (dao|dao2|daoFile|daoApi)");
        }
        System.out.println("[PropertyDrivenConfig] Sélection de l'implémentation: " + target);
        return bean;
    }

    // Résolution des placeholders @Value sans Spring Boot
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}

