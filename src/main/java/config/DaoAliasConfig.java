package config;

import dao.IDao;
import dao.DaoApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("alias")  // Activer avec: context.getEnvironment().setActiveProfiles("alias")
// Variante B : Alias "dao" qui renvoie DaoApi comme implémentation
// Pour utiliser cette variante, activer le profil "alias" ET désactiver les autres profils
public class DaoAliasConfig {
    // Alias "dao" qui renvoie DaoApi comme implémentation
    // Créer l'instance directement pour éviter la dépendance aux profils
    @Bean(name = "dao")
    public IDao daoAlias() {
        System.out.println("[DaoAliasConfig] Création de l'alias 'dao' -> DaoApi (résultat: 440.0)");
        return new DaoApi(); // alias "dao" -> "daoApi" (220.0 => 440.0)
    }
}



