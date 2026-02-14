package kz.z1z.asdsadsad.conf;

import kz.z1z.asdsadsad.CountryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionOperations;

@Component
public class CleanEntitiesCreatedByHibernateConf {

    @Autowired
    protected TestEntityManager entityManager;

    @Autowired
    protected TransactionOperations transactionOperations;

    public void wipeOutEntitiesCreatedByHibernate() {
        for (TestEntityInterceptor.CreatedEntityHolder e : TestEntityInterceptor.getCreatedEntities()) {
            removeCreatedEntity(e);
        }

        TestEntityInterceptor.clear();
    }

    private void removeCreatedEntity(TestEntityInterceptor.CreatedEntityHolder e) {
        transactionOperations.executeWithoutResult(_ -> {
            if (e.isDeleted()) {
                return;
            }

            Object entity = e.getEntity();
            System.out.println("Removing " + entity);

            // Remove each entity
            if (entityManager.getEntityManager().contains(entity)) {
                entityManager.remove(entity);
            } else {
                // If detached, merge first then remove
                Object merged = entityManager.merge(entity);
                entityManager.remove(merged);
            }
            System.out.println("Removed");
        });
    }

}
