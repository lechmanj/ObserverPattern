// Observer contract used by all panels.
// - update(...) for PUSH mode (payload received)
// - onNotified(...) for PULL mode (observer should query subject)
public interface UiObserver 
{
    // Push style update: the subject gives a compact diff
    void update(UiUpdate update);

    // Pull style: subject notifies and observer queries getters on the ref
    void onNotified(UiSubjectRef ref, Channel ch);

    // Optional lifecycle hooks
    default void onSubscribed(UiSubjectRef ref, Channel ch) {}
    default void onUnsubscribed(UiSubjectRef ref, Channel ch) {}
}