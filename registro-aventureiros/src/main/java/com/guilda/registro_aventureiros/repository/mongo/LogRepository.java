package com.guilda.registro_aventureiros.repository.mongo;

import com.guilda.registro_aventureiros.document.RegistroLog;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LogRepository extends MongoRepository<RegistroLog, String> {
}