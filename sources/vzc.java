// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vzc {
    public final wzc a;
    public final Surface b;
    public volatile boolean d;
    public volatile uzc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public vzc(wzc wzcVar, Surface surface, int i) {
        this.a = wzcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
