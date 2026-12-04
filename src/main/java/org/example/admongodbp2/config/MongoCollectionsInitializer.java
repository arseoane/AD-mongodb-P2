package org.example.admongodbp2.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoCollectionsInitializer {

    @Bean
    ApplicationRunner createCollections(MongoTemplate mongoTemplate) {
        return args -> {
            createCollectionIfMissing(mongoTemplate, "pokemon");
            createCollectionIfMissing(mongoTemplate, "entrenadores");
        };
    }

    private void createCollectionIfMissing(MongoTemplate mongoTemplate, String collectionName) {
        if (!mongoTemplate.collectionExists(collectionName)) {
            mongoTemplate.createCollection(collectionName);
        }
    }
}
