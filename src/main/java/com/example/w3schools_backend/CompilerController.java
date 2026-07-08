package com.example.w3schools_backend;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController; 
@RestController
@RequestMapping("/api/compiler")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CompilerController {

    @Autowired
    private JdbcTemplate jdbcTemplate; // 🚀 DB connector inject kiya

    @PostMapping("/run")
    public ResponseEntity<?> runCode(@RequestBody Map<String, String> request) {
        String language = request.get("language").toUpperCase();
        String code = request.get("code").trim();

        try {
            if ("SQL".equals(language)) {
                // 🚀 SQL Execution Workflow
                return executeSqlCode(code);
            } 
            else if ("JAVASCRIPT".equals(language) || "JS".equals(language)) {
                return ResponseEntity.ok(Map.of("output", executeCommand(new String[]{"node", "-e", code})));
            } 
            else if ("PYTHON".equals(language)) {
                return ResponseEntity.ok(Map.of("output", executeCommand(new String[]{"python", "-c", code})));
            } 
            else if ("JAVA".equals(language)) {
                return ResponseEntity.ok(Map.of("output", executeJavaCode(code)));
            } 
            else {
                return ResponseEntity.badRequest().body(Map.of("output", "Error: Unsupported execution language standard!"));
            }
        } catch (Exception e) {
            return ResponseEntity.ok(Map.of("output", "Runtime Error: " + e.getMessage()));
        }
    }

    // 🚀 core method to process SQL Strings and extract dynamic structured grids
    private ResponseEntity<?> executeSqlCode(String sqlQuery) {
        try {
            // Check mapping keyword layout safely
            String lowerQuery = sqlQuery.toLowerCase();
            
            if (lowerQuery.startsWith("select")) {
                // Return data mapping dynamic Map schema list grids
                List<Map<String, Object>> rows = jdbcTemplate.queryForList(sqlQuery);
                
                if (rows.isEmpty()) {
                    return ResponseEntity.ok(Map.of("type", "SQL_MSG", "output", "Query executed successfully. 0 rows returned."));
                }
                // Return dynamic matrix map rows directly to frontend table view
                return ResponseEntity.ok(Map.of("type", "SQL_DATA", "data", rows));
            } else {
                // For INSERT, UPDATE, DELETE, CREATE TABLE, DROP etc.
                int rowsAffected = jdbcTemplate.update(sqlQuery);
                return ResponseEntity.ok(Map.of("type", "SQL_MSG", "output", "Success: Query executed. " + rowsAffected + " rows affected."));
            }
        } catch (Exception e) {
            return ResponseEntity.ok(Map.of("type", "SQL_MSG", "output", "❌ SQL Error: " + e.getMessage()));
        }
    }

    private String executeCommand(String[] command) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process process = pb.start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) { output.append(line).append("\n"); }
        process.waitFor();
        return output.toString().trim();
    }

    private String executeJavaCode(String code) throws Exception {
        String tempDir = System.getProperty("java.io.tmpdir");
        java.nio.file.Path sourcePath = java.nio.file.Path.of(tempDir, "Main.java");
        java.nio.file.Files.writeString(sourcePath, code);

        ProcessBuilder compileBuilder = new ProcessBuilder("javac", sourcePath.toString());
        compileBuilder.redirectErrorStream(true);
        compileProcessRun(compileBuilder);

        ProcessBuilder runBuilder = new ProcessBuilder("java", "-cp", tempDir, "Main");
        runBuilder.redirectErrorStream(true);
        Process runProcess = runBuilder.start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(runProcess.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) { output.append(line).append("\n"); }
        return output.toString().trim();
    }

    private void compileProcessRun(ProcessBuilder pb) throws Exception {
        Process p = pb.start();
        p.waitFor();
    }
}