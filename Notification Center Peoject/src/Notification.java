import java.util.HashMap;
import java.util.Map;

public class Notification{
    private Map<ChannelType, Channel> channels = new HashMap<>();

    public void addChannel(Channel channel){
        channels.put(channel.type(), channel);
    }

    public Channel getChannel(ChannelType type){
        return channels.get(type);
    }

    public String sendNotification(ChannelType type, String message) {
        Channel channel = channels.get(type);
        return channel.send(message);
    }
}