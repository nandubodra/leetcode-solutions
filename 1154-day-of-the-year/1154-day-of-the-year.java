import java.time.LocalDate;
class Solution {
    public int dayOfYear(String date) {
        return LocalDate.parse(date).getDayOfYear();
    }
}
// Java ki built-in library use kiye hai pr ye shii nhi hai 