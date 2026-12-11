// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yrc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ zrc c;

    public yrc(zrc zrcVar, boolean z) {
        this.c = zrcVar;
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
        urc urcVar;
        if (this.a != null && (urcVar = this.c.r) != null) {
            if (this.b) {
                if (!(urcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!zr8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    urc urcVar2 = this.c.r;
                    if (z) {
                        urcVar2.b(surfaceTexture, true);
                    } else {
                        urcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    urc urcVar3 = this.c.r;
                    if (z2) {
                        urcVar3.c(urcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        urcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}
