// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yn8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final xn8 b;
    public boolean c;

    public yn8(xn8 xn8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = xn8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : cze.b("EGL_EXT_protected_content")) {
                return cze.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (y35 e2) {
            lqd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (yn8.class) {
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
                xn8 xn8Var = this.b;
                xn8Var.b.getClass();
                xn8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
