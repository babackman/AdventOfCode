import java.util.List;

public class Day03 {
    private char[][] _treeMap;
    private int _rowCount;
    private int _colCount;

    public static void Run(List<String> input)  {
        Day03 d  = new Day03(input);
        d.P1();
    }


    private Day03(List<String> mapInput){
        super();
        _rowCount= mapInput.size();
        _colCount= mapInput.get(0).length();
        _treeMap = new char[_rowCount][_colCount];
        for (int r=0; r<_rowCount; r++) {
            _treeMap[r] = mapInput.get(r).toCharArray();
        }
    }

    void P1(){
        int squares=CountSquaresInMap();
        System.out.println("Day 3 pt 1: "+squares);
    }

    boolean IsTree(int row, int col){
            if (row<0 || row>=_rowCount || col<0 || col>=_colCount) {
                return false;
            }
            return _treeMap[row][col]=='#';
        }


    private int CountSquaresInMap(){
        int squares = 0;
        for (int row=0; row<(_rowCount-1); row++){
            for (int col=0; col<(_colCount-1); col++){
                if (!IsTree(row, col))
                    continue;
                int maxSquareSize = Math.min(_rowCount-row-1, _colCount-col-1);
                for (int size=1; size <= maxSquareSize; size++){
                    if (IsTree(row, col+size)
                        && IsTree(row+size, col)
                        && IsTree(row+size, col+size)){
                        squares++;
                    }
                }
            }
        }
        return squares;
    }
}
