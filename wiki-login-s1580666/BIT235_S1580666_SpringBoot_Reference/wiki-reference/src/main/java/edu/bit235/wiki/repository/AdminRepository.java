// Zhixuan Li | S1580666 | 
package edu.bit235.wiki.repository;

import edu.bit235.wiki.model.AdminAccount;
import org.springframework.stereotype.Repository;

// Register the holder for the one demo account as a Spring bean.
@Repository
public class AdminRepository {
    // The Part A brief calls for one fixed credential pair and no database.
    private final AdminAccount account = new AdminAccount("zhixuan", "123");

    public AdminAccount administrator() {
        // Return the same immutable account on each request.
        return account;
    }
}
