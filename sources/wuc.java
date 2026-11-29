// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wuc {
    public final xuc a;
    public final Surface b;
    public volatile boolean d;
    public volatile vuc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public wuc(xuc xucVar, Surface surface, int i) {
        this.a = xucVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
