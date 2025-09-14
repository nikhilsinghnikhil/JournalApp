package net.nikhilDigest.JournalApp1.Repository;

import net.nikhilDigest.JournalApp1.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry , ObjectId> {


}
