public class NumberShapes{
    public static void main(String[] agrss){

       
char[][] zero = {
{'#', '#', '#', '#'},
{'#', ' ', ' ', '#'},
{'#', ' ', ' ', '#'},
{'#', ' ', ' ', '#'},
{'#', '#', '#', '#'}
};
    char[][] one = {
    {'#', ' ', ' ', ' '},
    {'#', ' ', ' ', ' '},
    {'#', ' ', ' ', ' '},
    {'#', ' ', ' ', ' '},
    {'#', ' ', ' ', ' '}
    };
        char[][] two = {
        {'#', '#', '#', '#'},
        {' ', ' ', ' ', '#'},
        {'#', '#', '#', '#'},
        {'#', ' ', ' ', ' '},
        {'#', '#', '#', '#'}
        };
            char[][] eight = {
            {'#', '#', '#', '#'},
            {'#', ' ', ' ', '#'},
            {'#', '#', '#', '#'},
            {'#', ' ', ' ', '#'},
            {'#', '#', '#', '#'}
            };
System.out.println("0");
for (int row = 0; row < 5; row++) {
    for (int column = 0; column < 4; column++) {
        System.out.print(zero[row][column]);
    }
         System.out.println();
}
System.out.println("\n1");
for (int row = 0; row < 5; row++) {
    for (int column = 0; column < 4; column++) {
        System.out.print(one[row][column]);
    }
            System.out.println();
}
    System.out.println("\n2");
    for (int row = 0; row < 5; row++) {
        for (int column = 0; column < 4; column++) {
            System.out.print(two[row][column]);
        }
        System.out.println();
         }   
        System.out.println("\n8");
        for (int row = 0; row < 5; row++) {
            for (int column = 0; column < 4; column++) {
                System.out.print(eight[row][column]);
            }
            System.out.println(); 
 }
}
}
