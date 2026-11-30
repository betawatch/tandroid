// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xvc {
    public final yvc a;
    public final Surface b;
    public volatile boolean d;
    public volatile wvc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public xvc(yvc yvcVar, Surface surface, int i) {
        this.a = yvcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
