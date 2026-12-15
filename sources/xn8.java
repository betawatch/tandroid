// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xn8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final wn8 b;
    public boolean c;

    public xn8(wn8 wn8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = wn8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : aze.b("EGL_EXT_protected_content")) {
                return aze.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (x35 e2) {
            jqd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (xn8.class) {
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
                wn8 wn8Var = this.b;
                wn8Var.b.getClass();
                wn8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
