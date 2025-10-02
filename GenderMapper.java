/**
 * Utility class to map between GUI gender values and database ENUM values
 * GUI uses: "Male", "Female", "Other"
 * Database uses: "M", "F", "Other"
 */
public class GenderMapper {
    
    /**
     * Convert GUI gender display value to database ENUM value
     * @param guiGender The gender value from GUI ("Male", "Female", "Other")
     * @return Database ENUM value ("M", "F", "Other")
     */
    public static String toDatabase(String guiGender) {
        if (guiGender == null || guiGender.trim().isEmpty()) {
            return "M"; // Default to Male
        }
        
        switch (guiGender.trim()) {
            case "Male":
                return "M";
            case "Female":
                return "F";
            case "Other":
                return "Other";
            default:
                // If already in database format, return as is
                if (guiGender.equals("M") || guiGender.equals("F")) {
                    return guiGender;
                }
                return "M"; // Default fallback
        }
    }
    
    /**
     * Convert database ENUM value to GUI display value
     * @param dbGender The gender value from database ("M", "F", "Other")
     * @return GUI display value ("Male", "Female", "Other")
     */
    public static String toGUI(String dbGender) {
        if (dbGender == null || dbGender.trim().isEmpty()) {
            return "Male"; // Default to Male
        }
        
        switch (dbGender.trim()) {
            case "M":
                return "Male";
            case "F":
                return "Female";
            case "Other":
                return "Other";
            default:
                // If already in GUI format, return as is
                if (dbGender.equals("Male") || dbGender.equals("Female")) {
                    return dbGender;
                }
                return "Male"; // Default fallback
        }
    }
    
    /**
     * Get the database index for ComboBox selection (0=Male, 1=Female, 2=Other)
     * @param dbGender The gender value from database ("M", "F", "Other")
     * @return Index for ComboBox (0, 1, or 2)
     */
    public static int toComboBoxIndex(String dbGender) {
        if (dbGender == null || dbGender.trim().isEmpty()) {
            return 0; // Default to Male
        }
        
        switch (dbGender.trim()) {
            case "M":
            case "Male":
                return 0;
            case "F":
            case "Female":
                return 1;
            case "Other":
                return 2;
            default:
                return 0; // Default fallback
        }
    }
}
