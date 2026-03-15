package context;

/**
 * Shared keys for ScenarioContext and FeatureContext (pgw approach).
 */
public final class ContextKeys {

    private ContextKeys() {
    }

    // API context keys
    public static final String PET_RESPONSE = "petResponse";
    public static final String PET_REQUEST = "petRequest";
    public static final String FETCHED_PET_RESPONSE = "fetchedResponse";
    public static final String PET_ID_PARAM = "petId";

}