package com.thevoxelbox.voxelsniper.update;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Lightweight parser for the update checker response. Intentionally avoids a JSON dependency.
 */
public final class UpdateCheckerParser {

    private UpdateCheckerParser() {
    }

    public static String extractLatestNameFromResponse(String response) {
        if (response == null) {
            return null;
        }
        Pattern p = Pattern.compile("\"name\"\\s*:\\s*\"([^\"]+)\"");
        Matcher m = p.matcher(response);
        String lastName = null;
        while (m.find()) {
            lastName = m.group(1);
        }
        return lastName;
    }

    /**
     * Extract the latest version, such as {@code 3.2.10}, from the update checker response.
     *
     * @param response the update checker response
     * @return the latest version, or {@code null} when no name was found
     * @since TODO
     */
    public static String latestVersionFromResponse(String response) {
        String lastName = extractLatestNameFromResponse(response);
        return lastName == null ? null : lastName.replace("FastAsyncVoxelSniper", "").trim();
    }

    /**
     * Compare two dotted versions number by number, so that {@code 3.2.10} is newer than {@code 3.2.9}.
     * Missing trailing numbers count as zero.
     *
     * @param first  the first version
     * @param second the second version
     * @return a negative number, zero or a positive number if the first version is older than, equal to or newer than the second
     * @throws NumberFormatException if a version contains anything other than numbers and dots
     * @since TODO
     */
    public static int compareVersions(String first, String second) {
        String[] firstParts = first.split("\\.", -1);
        String[] secondParts = second.split("\\.", -1);
        for (int i = 0; i < Math.max(firstParts.length, secondParts.length); i++) {
            int firstPart = i < firstParts.length ? Integer.parseInt(firstParts[i]) : 0;
            int secondPart = i < secondParts.length ? Integer.parseInt(secondParts[i]) : 0;
            if (firstPart != secondPart) {
                return Integer.compare(firstPart, secondPart);
            }
        }
        return 0;
    }
}
