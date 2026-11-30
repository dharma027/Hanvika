package com.hanvika.web.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/** Serves product media from the local uploads folders for the microsite. */
@RestController
public class HanvikaFileController {

    @Value("${hanvika.upload.root:${user.dir}/uploads}")
    private String uploadRoot;

    @RequestMapping(value = "/hanvika-files/{kind}/{filename:.+}", method = RequestMethod.GET)
    public ResponseEntity<byte[]> getFile(@PathVariable String kind, @PathVariable String filename) throws IOException {
        if (!("images".equals(kind) || "leaflets".equals(kind)) || filename.contains("/") || filename.contains("\\") || filename.contains("..")) {
            return ResponseEntity.notFound().build();
        }
        Path root = Paths.get(uploadRoot).toAbsolutePath().normalize();
        Path file = root.resolve(kind).resolve(filename).normalize();
        if (!file.startsWith(root) || !Files.isRegularFile(file)) return ResponseEntity.notFound().build();
        String detected = Files.probeContentType(file);
        if (detected == null) {
            String lower = filename.toLowerCase(java.util.Locale.ROOT);
            detected = lower.endsWith(".pdf") ? "application/pdf" : "image/jpeg";
        }
        MediaType type;
        try { type = MediaType.parseMediaType(detected); }
        catch (IllegalArgumentException ex) { type = MediaType.APPLICATION_OCTET_STREAM; }
        return ResponseEntity.ok()
                .contentType(type)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                .body(Files.readAllBytes(file));
    }
}
