// Lightweight reference passed to observers in PULL mode
// Observers call subject getters after receiving this
public interface UiSubjectRef 
{
    Channel getChannel();
}