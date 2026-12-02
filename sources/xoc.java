// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xoc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ yoc c;

    public xoc(yoc yocVar, boolean z) {
        this.c = yocVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0023, code lost:
    
        if (r1.hasSurface() == false) goto L18;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void run() {
        uoc uocVar;
        if (this.a != null && (uocVar = this.c.r) != null) {
            if (this.b) {
                if (!(uocVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!zo8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    uoc uocVar2 = this.c.r;
                    if (z) {
                        uocVar2.b(surfaceTexture, true);
                    } else {
                        uocVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    uoc uocVar3 = this.c.r;
                    if (z2) {
                        uocVar3.c(uocVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        uocVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}
