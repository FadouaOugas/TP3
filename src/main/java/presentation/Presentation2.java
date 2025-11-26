package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"dao", "metier", "config"})
@PropertySource(value = {"classpath:app.properties"}, ignoreResourceNotFound = true)
public class Presentation2 {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

        // ============================================================
        // STRATÉGIE 1 : SÉLECTION PAR PROFILS SPRING
        // ============================================================
        // Décommentez un profil pour tester la sélection par profils
        // context.getEnvironment().setActiveProfiles("dev");   // DaoImpl2 (150) => Résultat: 300.0
        // context.getEnvironment().setActiveProfiles("prod");  // DaoImpl  (100) => Résultat: 200.0
        // context.getEnvironment().setActiveProfiles("file");  // DaoFile  (180) => Résultat: 360.0
        // context.getEnvironment().setActiveProfiles("api");   // DaoApi   (220) => Résultat: 440.0

        // ============================================================
        // STRATÉGIE 2 : SÉLECTION PAR PROPRIÉTÉ EXTERNE
        // ============================================================
        // Laisser sans profils actifs pour que PropertyDrivenConfig 
        // sélectionne via app.properties (dao.target=dao|dao2|daoFile|daoApi)
        // Modifier app.properties pour changer l'implémentation

        // ============================================================
        // STRATÉGIE 3 : ALIAS VIA @Bean (DaoAliasConfig)
        // ============================================================
        // Commenter PropertyDrivenConfig et utiliser DaoAliasConfig
        // pour créer un alias "dao" -> "daoApi" (résultat: 440.0)

        context.register(Presentation2.class);
        context.refresh();

        // Récupération du bean IMetier
        IMetier metier = context.getBean(IMetier.class);

        System.out.println("Résultat = " + metier.calcul());
        context.close();
    }
}