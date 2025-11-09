// SubjectBase.java
import java.util.*;
import javax.swing.SwingUtilities;

public abstract class SubjectBase implements UiSubject, UiSubjectRef {
    private static class Entry {
        UiObserver obs;
        Set<Channel> chans = EnumSet.noneOf(Channel.class);
        Entry(UiObserver o, Channel... c) {
            obs = o;
            chans.addAll(Arrays.asList(c));
        }
    }

    private final List<Entry> observers = new ArrayList<>();
    private boolean pushMode = true; // default

    public void setPushMode(boolean push) { this.pushMode = push; }
    public boolean isPushMode() { return pushMode; }

    @Override
    public synchronized void register(UiObserver o, Channel... channels) 
    {
        observers.add(new Entry(o, channels));
        o.onSubscribed(this, channels[0]);
    }

    @Override
    public synchronized void unregister(UiObserver o, Channel... channels) 
    {
        observers.removeIf(e -> e.obs == o);
        o.onUnsubscribed(this, channels.length > 0 ? channels[0] : null);
    }

    protected synchronized void notifyObservers(Channel ch, UiUpdate update) 
    {
        Diagnostics.get().recordEvent(ch);
        for (Entry e : new ArrayList<>(observers)) {
            if (!e.chans.contains(ch)) continue;
            SwingUtilities.invokeLater(() -> {
                if (pushMode) e.obs.update(update);
                else e.obs.onNotified(this, ch);
                Diagnostics.get().recordLatency(ch, System.nanoTime() - update.timestamp);
            });
        }
    }
}