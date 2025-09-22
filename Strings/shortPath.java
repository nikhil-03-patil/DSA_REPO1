public class shortPath {
    public static float getShortestPath(String path){
        int x=0, y=0; 
        for(int i=0;i<path.length();i++){
            char dir = path.charAt(i); // get the direction

            //north
            if(dir == 'N'){
                y++;
            }
            //south
            else if(dir == 'S'){
                y--;
            }
            //east
            else if(dir == 'E'){
                x++;
            }
            //west 
            else if(dir == 'W'){
                x--;
            }
        }

        int x2 = x*x; // square of x
        int y2 = y*y; // square of y
        return (float)Math.sqrt(x2+y2); // return the square root of the sum of squares of x and y
    }
    public static void main(String[] args) {
        String path = "WNEENESENWN";
        System.out.println(getShortestPath(path));
    }
}
