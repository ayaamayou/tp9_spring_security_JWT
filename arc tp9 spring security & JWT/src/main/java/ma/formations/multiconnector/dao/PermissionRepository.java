package ma.formations.multiconnector.dao;

import ma.formations.multiconnector.service.model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
    Permission findByAuthority(String authority);
}
