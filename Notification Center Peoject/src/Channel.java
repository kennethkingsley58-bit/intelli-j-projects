public interface Channel {

    ChannelType type();
    String send(String message);
}
