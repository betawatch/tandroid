// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wj4 {
    public static w73 a(y7a y7aVar, dk8 dk8Var, gw2 gw2Var, ls4 ls4Var) {
        m24 m24Var = m24.a;
        byte b = 3;
        iw2 iw2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new w73(new zd4(y7aVar, new t73(gw2Var, (byte) 1), ls4Var), el2.a(new zi1(m24Var, iw2Var, b)), dk8Var, gw2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new w73(new zd4(y7aVar, xd4.c, ls4Var), el2.a(new zi1(m24Var, iw2Var, b)), dk8Var, gw2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && mt5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ez.e(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                ez.e(parentFile, "Failed to create directory: ");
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
