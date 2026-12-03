// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
