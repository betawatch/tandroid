// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xl8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final wl8 b;
    public boolean c;

    public xl8(wl8 wl8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = wl8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : ewe.b("EGL_EXT_protected_content")) {
                return ewe.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (e25 e2) {
            vnd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (xl8.class) {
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
                wl8 wl8Var = this.b;
                wl8Var.b.getClass();
                wl8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
