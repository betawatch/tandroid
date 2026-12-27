// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xng {
    public static void a(dc3 dc3Var) {
        if (dc3Var != null) {
            try {
                dc3Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
