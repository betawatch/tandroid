// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yu8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final xu8 b;
    public boolean c;

    public yu8(xu8 xu8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = xu8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : qkf.t("EGL_EXT_protected_content")) {
                return qkf.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (p95 e2) {
            flf.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (yu8.class) {
            if (!e) {
                d = a(context);
                e = true;
            }
            z = d != 0;
        }
        return z;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            if (!this.c) {
                xu8 xu8Var = this.b;
                xu8Var.b.getClass();
                xu8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
