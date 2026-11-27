package devpilot.backend.services.indexing;

import java.time.Instant;
import java.util.UUID;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import devpilot.backend.entity.IndexStatus;
import devpilot.backend.entity.Repository;
import devpilot.backend.repository.RepositoryRepository;
import devpilot.backend.services.RepoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class IndexingService {

    private final RepositoryRepository repositoryRepository;
    private final RepoService repoService;

    public IndexingService(RepositoryRepository repositoryRepository, RepoService repoService) {
        this.repositoryRepository = repositoryRepository;
        this.repoService = repoService;
    }

    @Transactional
    public Repository startIndexing(UUID repoId, UUID userId) {
        Repository repo = repoService.requireOwned(repoId, userId);
        repo.setIndexStatus(IndexStatus.INDEXING);
        repo.setErrorMessage(null);
        repo.setUpdatedAt(Instant.now());
        return repositoryRepository.save(repo);
    }

    @Async
    public void indexAsync(UUID repoId, UUID userId) {
        log.info("Starting async indexing for repo {} and user {}", repoId, userId);
    }
}
