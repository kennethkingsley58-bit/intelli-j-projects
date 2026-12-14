public class Push implements Channel {


    @Override
    public ChannelType type(){
        return ChannelType.Push;
    }

    @Override
    public String send(String message){
        return "Your Push Notification has been successfully delivered";
    }
}
