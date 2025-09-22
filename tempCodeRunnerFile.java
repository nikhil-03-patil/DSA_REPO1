for(int j=1; j<=cols;j++){  // inner loop for columns
                if(i == 1 || i == line || j == 1 || j == cols){  // condition for printing asterisk in form of matrix cells[i,j]
                    System.out.print("# ");
                }else{
                    System.out.print("  ");
                }
            }