package com.solveria.ai.infrastructure.vector.stub;

import com.solveria.ai.application.dto.RagChunkDto;
import com.solveria.ai.application.port.out.VectorStorePort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Stub VectorStorePort for test profile (when PgVector autoconfig is excluded).
 */
@Component
@Profile("test")
public class StubVectorStoreAdapter implements VectorStorePort {

    @Override
    public List<RagChunkDto> similaritySearch(String query, int topK, String tenantId, String namespace) {
        return List.of();
    }
}
