public class Button{

    private String[] states = {"On", "Auto On", "Off", "Auto Off"};
    private int[] afterPress = {1, 2, 3, 0};
    private int current = 2;


    public String getState(){
        return states[current];
    }


    public void press(){
        current = afterPress[current];
    }

  `4-        wje-[0-=`0E219[8R0}



