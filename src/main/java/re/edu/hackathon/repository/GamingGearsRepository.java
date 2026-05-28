package re.edu.hackathon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.edu.hackathon.entity.GamingGears;
import java.util.List;

@Repository
public interface GamingGearsRepository extends JpaRepository<GamingGears, Long> {
    // Chỉ cần method này để lấy tất cả (kể cả đã xóa mềm)
    List<GamingGears> findAll();
}