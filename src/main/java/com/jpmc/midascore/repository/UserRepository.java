//package com.jpmc.midascore.repository;
//
//import com.jpmc.midascore.entity.UserRecord;
//import org.springframework.data.repository.CrudRepository;
//
//public interface UserRepository extends CrudRepository<UserRecord, Long> {
//    UserRecord findById(long id);
//}

package com.jpmc.midascore.repository;

import com.jpmc.midascore.entity.UserRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserRecord, Long> {

    /**
     * This custom method allows us to find a user by their name.
     * Spring Data JPA automatically implements it for us based on the method name.
     */
    Optional<UserRecord> findByName(String name);

}