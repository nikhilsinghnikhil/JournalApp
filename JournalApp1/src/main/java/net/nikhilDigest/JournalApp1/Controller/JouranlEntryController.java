package net.nikhilDigest.JournalApp1.Controller;

import net.nikhilDigest.JournalApp1.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/_journal")
public class JouranlEntryController {

    private Map<ObjectId, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public Boolean createEntry(@RequestBody JournalEntry  myEntry){
        journalEntries.put(myEntry.getId() , myEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntry byId(@PathVariable ObjectId myId){
      return  journalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public JournalEntry deletebyId(@PathVariable ObjectId myId){
        return  journalEntries.remove(myId);
    }

    @PutMapping("id/{myId}")
    public JournalEntry updatebyId(@PathVariable ObjectId myId , @RequestBody JournalEntry  myEntry ){
        return journalEntries.put(myId , myEntry);
    }


}
