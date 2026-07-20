public class Theater {

    private char[][] seats;
    private int rows;
    private int cols;

    public Theater(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        seats = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                seats[i][j] = 'A';
            }
        }
    }

    public void displaySeats() {

        System.out.print("   ");

        for (int i = 1; i <= cols; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for (int i = 0; i < rows; i++) {

            System.out.print((char)('A' + i) + "  ");

            for (int j = 0; j < cols; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }
    }

    public boolean bookSeat(int row, int col) {

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return false;
        }

        if (seats[row][col] == 'B') {
            return false;
        }

        seats[row][col] = 'B';
        return true;
    }

    public boolean cancelSeat(int row, int col) {

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return false;
        }

        if (seats[row][col] == 'A') {
            return false;
        }

        seats[row][col] = 'A';
        return true;
    }
}