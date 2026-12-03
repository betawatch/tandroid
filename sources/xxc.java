// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xxc {
    public final yxc a;
    public final Surface b;
    public volatile boolean d;
    public volatile wxc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public xxc(yxc yxcVar, Surface surface, int i) {
        this.a = yxcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
