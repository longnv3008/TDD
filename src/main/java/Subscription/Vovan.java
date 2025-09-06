package Subscription;

import Stub.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import javax.management.OperationsException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

public class Vovan {
    public static void main(String[] args) throws OperationsException {
       SubscriptionRepository subscriptionRepository = new SubscriptionRepository();
       SubscriptionService serviceUnderTest = new SubscriptionService(subscriptionRepository);
       serviceUnderTest.unsubscribe("khanh.tx123@live.com");
    }
}
