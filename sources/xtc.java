// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xtc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ auc b;

    public /* synthetic */ xtc(auc aucVar, byte b) {
        this.a = b;
        this.b = aucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        auc aucVar = this.b;
        switch (b) {
            case 0:
                synchronized (aucVar.y) {
                    VideoFrame videoFrame = aucVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    aucVar.E = null;
                    vtc vtcVar = aucVar.r;
                    if (vtcVar == null || !vtcVar.hasSurface()) {
                        aucVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (aucVar.f) {
                        long j = aucVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = aucVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + aucVar.n;
                                    aucVar.h = j3;
                                    aucVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(aucVar.I) == 90 || Math.abs(aucVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (aucVar.F) {
                        f = aucVar.G;
                        if (f == 0.0f) {
                            f = rotatedHeight;
                        }
                    }
                    if (rotatedHeight > f) {
                        f3 = f / rotatedHeight;
                        f2 = 1.0f;
                    } else {
                        f2 = rotatedHeight / f;
                        f3 = 1.0f;
                    }
                    aucVar.x.reset();
                    aucVar.x.preTranslate(0.5f, 0.5f);
                    aucVar.x.preRotate(aucVar.I);
                    aucVar.x.preScale(aucVar.H ? -1.0f : 1.0f, 1.0f);
                    aucVar.x.preScale(f3, f2);
                    aucVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                aucVar.s.a(videoFrame, aucVar.w, aucVar.x, aucVar.r.surfaceWidth(), aucVar.r.surfaceHeight(), z2, false);
                                vtc vtcVar2 = aucVar.r;
                                EGLSurface eGLSurface2 = vtcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    vtcVar2.c(eGLSurface2);
                                    aucVar.s.a(videoFrame, aucVar.w, aucVar.x, aucVar.r.surfaceWidth(), aucVar.r.surfaceHeight(), z2, true);
                                    aucVar.r.e(true);
                                    aucVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                aucVar.r.e(false);
                                if (!aucVar.a) {
                                    aucVar.a = true;
                                    bm.f3(new cub((exb) aucVar, (byte) 6));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", aucVar.b + "Error while drawing frame", e);
                                aucVar.w.d();
                                wwc wwcVar = aucVar.s;
                                vwc vwcVar = wwcVar.d;
                                vwcVar.a = null;
                                int[] iArr = vwcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    vwcVar.b = null;
                                }
                                wwcVar.e = null;
                                aucVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    aucVar.d(z);
                    return;
                }
            default:
                vtc vtcVar3 = aucVar.r;
                if (vtcVar3 != null && vtcVar3.hasSurface()) {
                    aucVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    aucVar.r.e(false);
                }
                vtc vtcVar4 = aucVar.r;
                if (vtcVar4 == null || (eGLSurface = vtcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                vtcVar4.c(eGLSurface);
                aucVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                aucVar.r.e(true);
                aucVar.r.makeCurrent();
                return;
        }
    }
}
