package upc.edu.pe.eb7800u202516291.shared.infraestructure.events;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import upc.edu.pe.eb7800u202516291.shared.domain.model.aggregates.AbstractDomainAggregateRoot;

/**
 * Publishes domain events registered by aggregate roots.
 */
@Component
public class DomainEventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    public DomainEventPublisher(
            ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    /**
     * Publishes all registered events and then clears them.
     *
     * @param aggregate aggregate containing domain events
     * @param <T> aggregate type
     */
    public <T extends AbstractDomainAggregateRoot<T>>
    void publishAndClearEvents(T aggregate) {

        if (aggregate == null) {
            return;
        }

        aggregate.domainEvents()
                .forEach(applicationEventPublisher::publishEvent);

        aggregate.clearDomainEvents();
    }
}