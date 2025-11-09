// Minimal subject API used by the GUI layer.
public interface UiSubject 
{
    // Register observer for given channels. Implementations can add overloads.
    void register(UiObserver o, Channel... channels);

    // Unregister observer (either completely or for listed channels).
    void unregister(UiObserver o, Channel... channels);

    // Ask subject to produce a notification for a channel (used by TimeBar).
    void notify(Channel ch);
}