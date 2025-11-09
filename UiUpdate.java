// Compact push-payload used when subjects push diffs to observers
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class UiUpdate 
{
    public final Channel channel;
    public final long timestampNs;
    public final Map<String, Object> payload;

    // Keep payload small — keys to primitive values or short strings
    public UiUpdate(Channel channel, Map<String, Object> payload) 
    {
        this.channel = channel;
        this.timestampNs = System.nanoTime();
        this.payload = Collections.unmodifiableMap(new HashMap<>(payload));
    }
}