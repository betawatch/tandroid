// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yv8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final xv8 b;
    public boolean c;

    public yv8(xv8 xv8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = xv8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : ylf.t("EGL_EXT_protected_content")) {
                return ylf.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (q95 e2) {
            rmf.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (yv8.class) {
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
                xv8 xv8Var = this.b;
                xv8Var.b.getClass();
                xv8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
