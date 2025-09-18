package ru.itmo.pirsbd;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DirTest {

    @Test
    void write(@TempDir Path path) throws IOException, InterruptedException {
        Files.createDirectories(path);
        var file = path.resolve("x.txt");
        Files.write(
            file,
            List.of("foo", "bar"),
            StandardCharsets.UTF_8
        );
        Thread.sleep(1_000);
        assertThat(file).isNotEmptyFile();
    }

    @Test
    void emptyDir(@TempDir Path path) throws InterruptedException, IOException {
        Files.createDirectories(path);
        Thread.sleep(500);
        assertThat(path).isEmptyDirectory();
    }
}