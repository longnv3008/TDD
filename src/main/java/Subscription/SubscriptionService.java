package Subscription;

import javax.management.OperationsException;
import java.util.List;

public class SubscriptionService {
    SubscriptionRepository repository;
    public SubscriptionService(SubscriptionRepository repository) {
        this.repository = repository;
    }

    public void subscribe(String email) throws OperationsException {
        List<String> subscriberFromJson = this.repository.getAllSubscriber();
        if(!subscriberFromJson.contains(email)) {
            subscriberFromJson.add(email);
            this.repository.saveSubscriber(subscriberFromJson);
        }
        else
        {
            throw new OperationsException("Email " + email + " already in used!");
        }
    }

    public void unsubscribe(String email) {
        List<String> subscriberFromJson = this.repository.getAllSubscriber();
        if(subscriberFromJson.contains(email)) {
            subscriberFromJson.remove(email);
            this.repository.saveSubscriber(subscriberFromJson);
        }
    }
}
