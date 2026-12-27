// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wr4 {
    public static kd3 a(cqa cqaVar, jc5 jc5Var, m13 m13Var, t05 t05Var) {
        r94 r94Var = r94.a;
        byte b = 3;
        o13 o13Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new kd3(new nl4(cqaVar, new hd3(m13Var, (byte) 1), t05Var), bq2.a(new gl1(r94Var, o13Var, b)), jc5Var, m13Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new kd3(new nl4(cqaVar, ll4.c, t05Var), bq2.a(new gl1(r94Var, o13Var, b)), jc5Var, m13Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && g46.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                yz.b(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                yz.b(parentFile, "Failed to create directory: ");
                return;
            }
            try {
                Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
            } catch (Exception e) {
                throw new IOException("Failed to create directory: " + parentFile, e);
            }
        }
    }
}
