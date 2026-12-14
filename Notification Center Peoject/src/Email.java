public class Email implements Channel{

    @Override
    public ChannelType type() {
        return ChannelType.Email;
    }

    @Override
    public String send(String message) {
        return "Your Email has Been successfully delivered";
    }




}
