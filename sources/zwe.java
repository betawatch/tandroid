// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zwe {
    public final axe a;
    public final Surface b;
    public volatile boolean d;
    public volatile ywe e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public zwe(axe axeVar, Surface surface, int i) {
        this.a = axeVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
