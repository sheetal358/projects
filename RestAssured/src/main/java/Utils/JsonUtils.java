package Utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class JsonUtils {

    private static ObjectMapper objMapper = new ObjectMapper();

    public static Map<String, String> getJsonDataAsMap(String jsonFile) throws StreamReadException, DatabindException, IOException {
        // Construct the complete file path using user directory
        String completeFilePath = System.getProperty("user.dir") + "/src/test/resources/airlines/" + jsonFile;

        // Read JSON file and convert it to a Map<String, String>
        Map<String, String> data = objMapper.readValue(new File(completeFilePath), new TypeReference<Map<String, String>>() {});

        return data;
    }
}