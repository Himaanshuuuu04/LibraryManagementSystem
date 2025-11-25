// File: BookCategory.java
/**
 * Enum representing different categories of books in the library.
 */
public enum BookCategory {
    FICTION("Fiction", "FIC"),
    NON_FICTION("Non-Fiction", "NF"),
    SCIENCE("Science", "SCI"),
    TECHNOLOGY("Technology", "TECH"),
    HISTORY("History", "HIST"),
    BIOGRAPHY("Biography", "BIO"),
    SELF_HELP("Self-Help", "SH"),
    MYSTERY("Mystery", "MYS"),
    ROMANCE("Romance", "ROM"),
    CHILDREN("Children", "CHD"),
    EDUCATION("Education", "EDU"),
    REFERENCE("Reference", "REF");

    private final String displayName;
    private final String code;

    BookCategory(String displayName, String code) {
        this.displayName = displayName;
        this.code = code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCode() {
        return code;
    }

    public static BookCategory fromCode(String code) {
        for (BookCategory category : values()) {
            if (category.code.equalsIgnoreCase(code)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown category code: " + code);
    }

    @Override
    public String toString() {
        return displayName;
    }
}
