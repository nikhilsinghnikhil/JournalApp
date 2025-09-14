package net.nikhilDigest.JournalApp1.Repository;

import net.nikhilDigest.JournalApp1.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
        User findByUserName(String userName);

    boolean deleteByUserName(String name);
}
