package persistence;

import org.json.JSONObject;

// SOURCE: JSON Serialization Demo

public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
