package PayloadBuilder;

import org.json.simple.JSONObject;

public class TestimonialPayload {

    public static JSONObject createtestimonial(String title, String content, Number rating, Boolean isPublic) {
        JSONObject createtestimonial = new JSONObject();
        createtestimonial.put("title", title);
        createtestimonial.put("content", content);
        createtestimonial.put("rating", rating);
        createtestimonial.put("isPublic", isPublic);


        return createtestimonial;

    }

    public static JSONObject updatetestimonial(String title, String content, Number rating) {
        JSONObject updatetestimonial = new JSONObject();
        updatetestimonial.put("title", title);
        updatetestimonial.put("content", content);
        updatetestimonial.put("rating", rating);

        return updatetestimonial;
    }

}