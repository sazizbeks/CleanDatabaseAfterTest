package kz.z1z.asdsadsad.conf;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.hibernate.internal.SessionFactoryImpl;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class HibernateListenerConfigurer implements ApplicationListener<ApplicationReadyEvent> {

    @PersistenceUnit
    private EntityManagerFactory entityManagerFactory;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        SessionFactoryImpl sessionFactory = entityManagerFactory.unwrap(SessionFactoryImpl.class);
        EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
        registry.getEventListenerGroup(EventType.POST_INSERT).appendListener(new TestEntityInterceptor());
        registry.getEventListenerGroup(EventType.POST_DELETE).appendListener(new TestEntityInterceptor());
    }
}
