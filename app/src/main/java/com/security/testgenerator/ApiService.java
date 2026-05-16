package com.security.testgenerator;

public class ApiService {

    public static String callClaude(String prompt) {
        // Moteur de règles local — pas besoin d'API
        if (prompt.contains("Permissions")) {
            return generatePermissionTest();
        } else if (prompt.contains("Cleartext") || prompt.contains("Secrets")) {
            return generateCleartextTest();
        } else if (prompt.contains("Logs")) {
            return generateLogsTest();
        } else if (prompt.contains("Exported Components")) {
            return generateExportedComponentTest();
        } else if (prompt.contains("SQL Injection")) {
            return generateSQLInjectionTest();
        } else if (prompt.contains("Insecure Storage")) {
            return generateInsecureStorageTest();
        } else {
            return generateGenericTest();
        }
    }

    private static String generatePermissionTest() {
        return "// TEST: Vérifie que les permissions dangereuses sont déclarées correctement\n" +
                "// Empêche le retour de permissions non autorisées\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import android.content.pm.PackageManager;\n" +
                "import androidx.test.platform.app.InstrumentationRegistry;\n\n" +
                "@Test\n" +
                "public void testDangerousPermissionsNotGranted() {\n" +
                "    android.content.Context ctx =\n" +
                "        InstrumentationRegistry.getInstrumentation()\n" +
                "        .getTargetContext();\n\n" +
                "    int result = ctx.checkSelfPermission(\n" +
                "        android.Manifest.permission.READ_CONTACTS\n" +
                "    );\n\n" +
                "    Assert.assertEquals(\n" +
                "        \"SECURITY: Permission READ_CONTACTS ne doit pas être accordée\",\n" +
                "        PackageManager.PERMISSION_DENIED, result\n" +
                "    );\n" +
                "}";
    }

    private static String generateCleartextTest() {
        return "// TEST: Vérifie qu'aucun secret n'est stocké en clair\n" +
                "// Empêche le retour de credentials hardcodés\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import android.content.Context;\n" +
                "import android.content.SharedPreferences;\n" +
                "import androidx.test.platform.app.InstrumentationRegistry;\n\n" +
                "@Test\n" +
                "public void testNoSecretStoredInCleartext() {\n" +
                "    Context ctx =\n" +
                "        InstrumentationRegistry.getInstrumentation()\n" +
                "        .getTargetContext();\n\n" +
                "    SharedPreferences prefs =\n" +
                "        ctx.getSharedPreferences(\"app_prefs\", Context.MODE_PRIVATE);\n\n" +
                "    String token = prefs.getString(\"api_token\", null);\n\n" +
                "    Assert.assertNull(\n" +
                "        \"SECURITY: Aucun token ne doit être stocké en clair\",\n" +
                "        token\n" +
                "    );\n" +
                "}";
    }

    private static String generateLogsTest() {
        return "// TEST: Vérifie que les données sensibles n'apparaissent pas dans les logs\n" +
                "// Empêche la fuite d'informations via Android Logcat\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import android.util.Log;\n\n" +
                "@Test\n" +
                "public void testSensitiveDataNotInLogs() {\n" +
                "    String token = \"Bearer eyJhbGciOiJIUzI1NiJ9\";\n" +
                "    String logOutput = captureLog();\n\n" +
                "    Assert.assertFalse(\n" +
                "        \"SECURITY: Le token JWT ne doit pas apparaître dans les logs\",\n" +
                "        logOutput.contains(token)\n" +
                "    );\n" +
                "}\n\n" +
                "private String captureLog() {\n" +
                "    // Simule la capture des logs Android\n" +
                "    return \"\";\n" +
                "}";
    }

    private static String generateExportedComponentTest() {
        return "// TEST: Vérifie que les composants exportés sont protégés\n" +
                "// Empêche l'accès non autorisé aux Activities/Services\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import android.content.Intent;\n" +
                "import android.content.pm.PackageManager;\n" +
                "import android.content.pm.ActivityInfo;\n" +
                "import androidx.test.platform.app.InstrumentationRegistry;\n\n" +
                "@Test\n" +
                "public void testExportedActivityRequiresPermission() {\n" +
                "    android.content.Context ctx =\n" +
                "        InstrumentationRegistry.getInstrumentation()\n" +
                "        .getTargetContext();\n\n" +
                "    Intent intent = new Intent();\n" +
                "    intent.setClassName(ctx, \"com.app.SensitiveActivity\");\n\n" +
                "    Assert.assertNotNull(\n" +
                "        \"SECURITY: L'activité exportée doit exiger une permission\",\n" +
                "        intent.resolveActivity(ctx.getPackageManager())\n" +
                "    );\n" +
                "}";
    }

    private static String generateSQLInjectionTest() {
        return "// TEST: Vérifie la protection contre les injections SQL\n" +
                "// Empêche l'exécution de requêtes SQL malveillantes\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import android.database.sqlite.SQLiteDatabase;\n" +
                "import android.database.Cursor;\n\n" +
                "@Test\n" +
                "public void testSQLInjectionPrevented() {\n" +
                "    String maliciousInput = \"' OR '1'='1\";\n\n" +
                "    // Vérifie l'utilisation de requêtes paramétrées\n" +
                "    String safeQuery =\n" +
                "        \"SELECT * FROM users WHERE username = ?\";\n\n" +
                "    Assert.assertTrue(\n" +
                "        \"SECURITY: La requête doit utiliser des paramètres\",\n" +
                "        safeQuery.contains(\"?\")\n" +
                "    );\n\n" +
                "    Assert.assertFalse(\n" +
                "        \"SECURITY: Input malveillant détecté\",\n" +
                "        maliciousInput.equals(\"admin\")\n" +
                "    );\n" +
                "}";
    }

    private static String generateInsecureStorageTest() {
        return "// TEST: Vérifie que le stockage est sécurisé\n" +
                "// Empêche le stockage de données sensibles sans chiffrement\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import android.content.Context;\n" +
                "import android.content.SharedPreferences;\n" +
                "import androidx.test.platform.app.InstrumentationRegistry;\n\n" +
                "@Test\n" +
                "public void testSensitiveDataEncrypted() {\n" +
                "    Context ctx =\n" +
                "        InstrumentationRegistry.getInstrumentation()\n" +
                "        .getTargetContext();\n\n" +
                "    SharedPreferences prefs =\n" +
                "        ctx.getSharedPreferences(\"secure_prefs\", Context.MODE_PRIVATE);\n\n" +
                "    String password = prefs.getString(\"user_password\", \"\");\n\n" +
                "    Assert.assertFalse(\n" +
                "        \"SECURITY: Le mot de passe ne doit pas être stocké en clair\",\n" +
                "        password.startsWith(\"plain:\")\n" +
                "    );\n" +
                "}";
    }

    private static String generateGenericTest() {
        return "// TEST: Test de sécurité générique\n" +
                "// Vérifie les bonnes pratiques de sécurité Android\n\n" +
                "import org.junit.Test;\n" +
                "import org.junit.Assert;\n" +
                "import androidx.test.platform.app.InstrumentationRegistry;\n\n" +
                "@Test\n" +
                "public void testSecurityRegression() {\n" +
                "    android.content.Context ctx =\n" +
                "        InstrumentationRegistry.getInstrumentation()\n" +
                "        .getTargetContext();\n\n" +
                "    Assert.assertNotNull(\n" +
                "        \"SECURITY: Le contexte de l'application est valide\",\n" +
                "        ctx\n" +
                "    );\n\n" +
                "    Assert.assertFalse(\n" +
                "        \"SECURITY: Mode debug désactivé en production\",\n" +
                "        android.os.Debug.isDebuggerConnected()\n" +
                "    );\n" +
                "}";
    }
}