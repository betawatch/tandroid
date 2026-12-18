// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zq4 {
    public static pc3 a(spa spaVar, kf8 kf8Var, t03 t03Var, vz4 vz4Var) {
        r84 r84Var = r84.a;
        byte b = 3;
        v03 v03Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new pc3(new rk4(spaVar, new mc3(t03Var, (byte) 1), vz4Var), ip2.a(new ok1(r84Var, v03Var, b)), kf8Var, t03Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new pc3(new rk4(spaVar, pk4.c, vz4Var), ip2.a(new ok1(r84Var, v03Var, b)), kf8Var, t03Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && j36.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                wg.e(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                wg.e(parentFile, "Failed to create directory: ");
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
