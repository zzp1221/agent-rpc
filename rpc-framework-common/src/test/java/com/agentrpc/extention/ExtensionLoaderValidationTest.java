package com.agentrpc.extention;

import com.agentrpc.extension.ExtensionLoader;
import com.agentrpc.extension.SPI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ExtensionLoaderValidationTest {

    @Test
    void shouldRejectConfiguredClassThatDoesNotImplementSpi() {
        ExtensionLoader<InvalidExtension> loader =
                ExtensionLoader.getExtensionLoader(InvalidExtension.class);

        assertThrows(IllegalStateException.class,
                () -> loader.getExtension("invalid"));
    }

    @Test
    void shouldRejectMalformedSpiEntry() {
        ExtensionLoader<MalformedExtension> loader =
                ExtensionLoader.getExtensionLoader(MalformedExtension.class);

        assertThrows(IllegalStateException.class,
                () -> loader.getExtension("anything"));
    }
}

@SPI
interface InvalidExtension {
}

@SPI
interface MalformedExtension {
}
