public class SMS implements Channel{

    @Override
    public ChannelType type(){
        return ChannelType.SMS;
    }

    @Override
    public String send(String message) {
        return "Your SMS has Been successfully delivered";
    }
}
