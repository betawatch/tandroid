// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ztc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ auc c;

    public ztc(auc aucVar, boolean z) {
        this.c = aucVar;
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
        vtc vtcVar;
        if (this.a != null && (vtcVar = this.c.r) != null) {
            if (this.b) {
                if (!(vtcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!ct8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    vtc vtcVar2 = this.c.r;
                    if (z) {
                        vtcVar2.b(surfaceTexture, true);
                    } else {
                        vtcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    vtc vtcVar3 = this.c.r;
                    if (z2) {
                        vtcVar3.c(vtcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        vtcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}
