import com.sun.source.util.JavacTask;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

/**
 * Parses every .java file under a directory and fails if any of them has a syntax error.
 *
 * It only parses. The solutions rely on imports and classes the judges provide (TreeNode,
 * ListNode, ...) and many share a class name, so they can't be compiled together. Everything runs
 * in one JVM because starting javac once per file is slow.
 *
 * Usage (JDK 21 or later): java scripts/CheckSyntax.java [directory]
 */
class CheckSyntax {
    public static void main(String[] args) throws IOException {
        Path root = Path.of(args.length > 0 ? args[0] : ".");
        List<Path> files = findJavaFiles(root);
        if (files.isEmpty()) {
            // Checking nothing should not look like a pass
            System.err.println("No .java files found under " + root);
            System.exit(2);
        }

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        // Pin the language level so newer JDKs don't accept syntax that CI rejects
        List<String> options = List.of("--release", "21", "-proc:none");
        int badFiles = 0;
        try (StandardJavaFileManager fm = compiler.getStandardFileManager(null, null, null)) {
            for (Path file : files) {
                DiagnosticCollector<JavaFileObject> found = new DiagnosticCollector<>();
                JavacTask task = (JavacTask) compiler.getTask(
                        null, fm, found, options, null, fm.getJavaFileObjects(file));
                task.parse();

                boolean bad = false;
                for (Diagnostic<? extends JavaFileObject> d : found.getDiagnostics()) {
                    if (d.getKind() != Diagnostic.Kind.ERROR) continue;
                    bad = true;
                    System.out.println(
                            file + ":" + d.getLineNumber() + ": " + d.getMessage(Locale.ENGLISH));
                }
                if (bad) badFiles++;
            }
        }

        System.out.println(files.size() + " files parsed, " + badFiles + " with syntax errors");
        if (badFiles > 0) System.exit(1);
    }

    private static List<Path> findJavaFiles(Path root) throws IOException {
        List<Path> files = new ArrayList<>();
        Files.walkFileTree(root, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                // Skip .git, .worktrees and other hidden folders below the root
                boolean hidden = !dir.equals(root) && dir.getFileName().toString().startsWith(".");
                return hidden ? FileVisitResult.SKIP_SUBTREE : FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                if (file.toString().endsWith(".java")) files.add(file);
                return FileVisitResult.CONTINUE;
            }
        });
        Collections.sort(files);
        return files;
    }
}
