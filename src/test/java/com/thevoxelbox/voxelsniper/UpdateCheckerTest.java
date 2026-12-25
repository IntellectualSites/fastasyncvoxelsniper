package com.thevoxelbox.voxelsniper;

import com.thevoxelbox.voxelsniper.update.UpdateCheckerParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateCheckerTest {

    @Test
    public void extractsLastName() {
        String response = "[{\"name\":\"FastAsyncVoxelSniper 3.3.0\"},{\"name\":\"FastAsyncVoxelSniper 3.4.1\"}]";
        String last = UpdateCheckerParser.extractLatestNameFromResponse(response);
        assertEquals("FastAsyncVoxelSniper 3.4.1", last);
    }

    @Test
    public void returnsNullWhenNoName() {
        String response = "{\"id\":1}";
        String last = UpdateCheckerParser.extractLatestNameFromResponse(response);
        assertNull(last);
    }

    @Test
    public void latestVersionStripsPluginName() {
        String response = "[{\"name\":\"FastAsyncVoxelSniper 3.4.1\"}]";
        assertEquals("3.4.1", UpdateCheckerParser.latestVersionFromResponse(response));
    }

    @Test
    public void latestVersionIsNullWhenNoName() {
        assertNull(UpdateCheckerParser.latestVersionFromResponse("[]"));
    }

    @Test
    public void comparesVersionsNumerically() {
        assertTrue(UpdateCheckerParser.compareVersions("3.2.10", "3.2.9") > 0);
        assertTrue(UpdateCheckerParser.compareVersions("3.2.10", "3.2.5") > 0);
        assertTrue(UpdateCheckerParser.compareVersions("3.10.0", "3.9.9") > 0);
        assertTrue(UpdateCheckerParser.compareVersions("3.2.5", "3.2.6") < 0);
        assertEquals(0, UpdateCheckerParser.compareVersions("3.2.5", "3.2.5"));
        assertEquals(0, UpdateCheckerParser.compareVersions("3.3", "3.3.0"));
    }

    @Test
    public void rejectsNonNumericVersions() {
        assertThrows(NumberFormatException.class, () -> UpdateCheckerParser.compareVersions("latest", "3.2.5"));
    }
}
