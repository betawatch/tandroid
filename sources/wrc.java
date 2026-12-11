// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class wrc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zrc b;

    public /* synthetic */ wrc(zrc zrcVar, byte b) {
        this.a = b;
        this.b = zrcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        zrc zrcVar = this.b;
        switch (b) {
            case 0:
                synchronized (zrcVar.y) {
                    VideoFrame videoFrame = zrcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    zrcVar.E = null;
                    urc urcVar = zrcVar.r;
                    if (urcVar == null || !urcVar.hasSurface()) {
                        zrcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (zrcVar.f) {
                        long j = zrcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = zrcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + zrcVar.n;
                                    zrcVar.h = j3;
                                    zrcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(zrcVar.I) == 90 || Math.abs(zrcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (zrcVar.F) {
                        f = zrcVar.G;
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
                    zrcVar.x.reset();
                    zrcVar.x.preTranslate(0.5f, 0.5f);
                    zrcVar.x.preRotate(zrcVar.I);
                    zrcVar.x.preScale(zrcVar.H ? -1.0f : 1.0f, 1.0f);
                    zrcVar.x.preScale(f3, f2);
                    zrcVar.x.preTranslate(-0.5f, -0.5f);
                    byte b2 = 3;
                    if (z) {
                        try {
                            try {
                                zrcVar.s.a(videoFrame, zrcVar.w, zrcVar.x, zrcVar.r.surfaceWidth(), zrcVar.r.surfaceHeight(), z2, false);
                                urc urcVar2 = zrcVar.r;
                                EGLSurface eGLSurface2 = urcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    urcVar2.c(eGLSurface2);
                                    zrcVar.s.a(videoFrame, zrcVar.w, zrcVar.x, zrcVar.r.surfaceWidth(), zrcVar.r.surfaceHeight(), z2, true);
                                    zrcVar.r.e(true);
                                    zrcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                zrcVar.r.e(false);
                                if (!zrcVar.a) {
                                    zrcVar.a = true;
                                    am.f3(new hub((kvb) zrcVar, b2));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", zrcVar.b + "Error while drawing frame", e);
                                zrcVar.w.d();
                                vuc vucVar = zrcVar.s;
                                uuc uucVar = vucVar.d;
                                uucVar.a = null;
                                int[] iArr = uucVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    uucVar.b = null;
                                }
                                vucVar.e = null;
                                zrcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    zrcVar.d(z);
                    return;
                }
            default:
                urc urcVar3 = zrcVar.r;
                if (urcVar3 != null && urcVar3.hasSurface()) {
                    zrcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    zrcVar.r.e(false);
                }
                urc urcVar4 = zrcVar.r;
                if (urcVar4 == null || (eGLSurface = urcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                urcVar4.c(eGLSurface);
                zrcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                zrcVar.r.e(true);
                zrcVar.r.makeCurrent();
                return;
        }
    }
}
