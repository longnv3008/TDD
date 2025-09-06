package Subscription;

import org.junit.jupiter.api.Test;

import javax.management.OperationsException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class SubscriptionTest {
    @Test
    public void subscribe_success_with_valid_email() throws OperationsException {
        List<String> listSubscriber = new ArrayList<>();
        SubscriptionRepository subscriptionRepository = mock(SubscriptionRepository.class);

        when(subscriptionRepository.getAllSubscriber()).thenReturn(listSubscriber);
        SubscriptionService subscription = new SubscriptionService(subscriptionRepository);
        String email = "khanh.tx@live.com";
        subscription.subscribe(email);

        verify(subscriptionRepository, times(1)).saveSubscriber(listSubscriber);
    }

    @Test
    public void subscribe_unsuccessful_with_email_already_in_use()
    {
        List<String> listSubscriber = Arrays.asList("khanh.tx@live.com");
        SubscriptionRepository subscriptionRepository = mock(SubscriptionRepository.class);
        when(subscriptionRepository.getAllSubscriber()).thenReturn(listSubscriber);

        SubscriptionService subscription = new SubscriptionService(subscriptionRepository);
        String email = "khanh.tx@live.com";

        Exception ex = assertThrows(OperationsException.class, ()->subscription.subscribe(email));
        assertThat(ex.getMessage(), equalTo("Email "+ email +" already in used!"));

        verify(subscriptionRepository, times(0)).saveSubscriber(listSubscriber);

    }

    @Test
    public void remove_subscriber_from_json_with_valid_email() {
        List<String> listSubscriber = new ArrayList<>();
        listSubscriber.add("khanh.tx@live.com");

        SubscriptionRepository subscriptionRepository = mock(SubscriptionRepository.class);
        when(subscriptionRepository.getAllSubscriber()).thenReturn(listSubscriber);
        SubscriptionService subscription = new SubscriptionService(subscriptionRepository);
        String email = "khanh.tx@live.com";
        subscription.unsubscribe(email);

        assertThat(subscriptionRepository.getAllSubscriber(), hasSize(0));
        verify(subscriptionRepository, times(1)).saveSubscriber(listSubscriber);
    }
}
