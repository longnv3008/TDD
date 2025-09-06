package Subscription;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SubscriptionRepository {
    public void saveSubscriber(List<String> listSubscriber) {
        Gson gson = new Gson();

        try (FileWriter writer = new FileWriter("C://TDD/subscriber.json")) {
            gson.toJson(listSubscriber, writer);
            System.out.println("List saved to JSON file successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<String> getAllSubscriber() {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<String>>() {}.getType();

        try (FileReader reader = new FileReader("C://TDD/subscriber.json")) {
            List<String> userRead = gson.fromJson(reader, listType);
            return userRead;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
