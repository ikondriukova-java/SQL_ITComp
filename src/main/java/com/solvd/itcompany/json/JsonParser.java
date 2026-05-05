package com.solvd.itcompany.json;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.solvd.itcompany.models.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class JsonParser {

    private static final Logger LOGGER = LoggerFactory.getLogger(JsonParser.class);
    private static final ObjectMapper MAPPER = buildMapper();

    private static ObjectMapper buildMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        return mapper;
    }

    public static void serialize(User user, OutputStream out) throws IOException {
        MAPPER.writeValue(out, user);
        LOGGER.info("User serialized to JSON: {}", user.getName());
    }

    public static User deserialize(InputStream in) throws IOException {
        User user = MAPPER.readValue(in, User.class);
        LOGGER.info("User deserialized from JSON: {}", user.getName());
        return user;
    }
}
