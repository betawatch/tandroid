// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wxc {
    public final xxc a;
    public final Surface b;
    public volatile boolean d;
    public volatile vxc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public wxc(xxc xxcVar, Surface surface, int i) {
        this.a = xxcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
