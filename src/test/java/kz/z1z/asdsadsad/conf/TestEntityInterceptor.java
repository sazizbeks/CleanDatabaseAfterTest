package kz.z1z.asdsadsad.conf;

import kz.z1z.asdsadsad.entity.AbstractEntity;
import org.hibernate.event.spi.PostDeleteEvent;
import org.hibernate.event.spi.PostDeleteEventListener;
import org.hibernate.event.spi.PostInsertEvent;
import org.hibernate.event.spi.PostInsertEventListener;
import java.util.ArrayList;
import java.util.List;

public class TestEntityInterceptor implements PostInsertEventListener, PostDeleteEventListener {

    private static final ThreadLocal<List<CreatedEntityHolder>> CREATED_ENTITIES = ThreadLocal.withInitial(ArrayList::new);

    @Override
    public void onPostInsert(PostInsertEvent event) {
        CREATED_ENTITIES.get().add(new CreatedEntityHolder((AbstractEntity) event.getEntity()));
    }

    @Override
    public void onPostDelete(PostDeleteEvent event) {
        System.out.println("On post delete " + event.getEntity());
        List<CreatedEntityHolder> createdEntities = CREATED_ENTITIES.get();
        for (CreatedEntityHolder createdEntityHolder : createdEntities) {
            if (createdEntityHolder.getEntity().equals(event.getEntity())) {
                createdEntityHolder.setDeleted(true);
            }
        }
    }

    public static List<CreatedEntityHolder> getCreatedEntities() {
        return CREATED_ENTITIES.get();
    }

    public static void clear() {
        CREATED_ENTITIES.get().clear();
    }

    public static class CreatedEntityHolder {
        private AbstractEntity entity;
        private boolean deleted;

        public CreatedEntityHolder(AbstractEntity entity) {
            this.entity = entity;
            this.deleted = false;
        }

        public AbstractEntity getEntity() {
            return entity;
        }

        public void setEntity(AbstractEntity entity) {
            this.entity = entity;
        }

        public boolean isDeleted() {
            return deleted;
        }

        public void setDeleted(boolean deleted) {
            this.deleted = deleted;
        }
    }
}
