package studycase;

public class HospitalSeatAllocation {

    public static void main(String[] args) {

        int[][] ward = {
            {0, 1, 0, 0, 1},
            {1, 1, 1, 0, 0},
            {0, 0, 0, 1, 0},
            {1, 0, 1, 0, 0}
        };

        int totalEmptyBeds = 0;
        int maxEmptyBeds = 0;
        int maxEmptyRow = 0;

        // Process each row
        for (int i = 0; i < ward.length; i++) {

            int rowEmptyCount = 0;

            for (int j = 0; j < ward[i].length; j++) {

                if (ward[i][j] == 0) {
                    rowEmptyCount++;
                    totalEmptyBeds++;
                }
            }

            // Check if this row has more empty beds
            if (rowEmptyCount > maxEmptyBeds) {
                maxEmptyBeds = rowEmptyCount;
                maxEmptyRow = i; // row index
            }
        }

        System.out.println("Total empty beds in the ward = " + totalEmptyBeds);
        System.out.println("Row with maximum empty beds = Row " + (maxEmptyRow + 1));
    }
}
