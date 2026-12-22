public class AsciiArt{
    public static void main(String[] args){
    
        char[][] myArt = new char[9][15];
        
        for (int row = 0; row < myArt.length; row++){
            for(int column = 0; column < myArt[row].length; column++){
                myArt[row][column] = ' ';
        }
    }    
                    myArt[0][7] = '/';
                    myArt[0][8] = '\\';

                        myArt[1][6] = '/';
                        myArt[1][9] = '\\';

                            myArt[2][5] = '/';
                            myArt[2][10] = '\\';

                            myArt[3][4] = '/';
                            myArt[3][11] = '\\';

                                myArt[4][3] = '/';
                                myArt[4][4] = '_';
                                myArt[4][5] = '_';
                                myArt[4][6] = '_';
                                myArt[4][7] = '_';
                                myArt[4][8] = '_';
                                myArt[4][9] = '_';
                                myArt[4][10] = '_';
                                myArt[4][11] = '\\';

                                    myArt[5][3] = '_';
                                    myArt[5][11] = '|';

                                        myArt[6][3] = '|';
                                        myArt[6][5] = '[';
                                        myArt[6][6] = ']';
                                        myArt[6][8] = '[';
                                        myArt[6][9] = ']';
                                        myArt[6][11] = '|';

                                            myArt[7][3] = '|';
                                            myArt[7][7] = '|';
                                            myArt[7][11] = '|';

                                                myArt[8][3] = '|';
                                                myArt[8][4] = '_';
                                                myArt[8][5] = '_';
                                                myArt[8][6] = '_';
                                                myArt[8][7] = '|';
                                                myArt[8][8] = '_';
                                                myArt[8][9] = '_';
                                                myArt[8][10] = '_';
                                                myArt[8][11] = '|';
                                                                                                                                  
    for(int row = 0; row < myArt.length; row++){
        for(int column = 0; column < myArt.length; column++){
    System.out.print(myArt[row][column]);   
        
    }
        System.out.println();
        }
      }   
    }
