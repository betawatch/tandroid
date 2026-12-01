// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class voc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yoc b;

    public /* synthetic */ voc(yoc yocVar, byte b) {
        this.a = b;
        this.b = yocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        yoc yocVar = this.b;
        switch (b) {
            case 0:
                synchronized (yocVar.y) {
                    VideoFrame videoFrame = yocVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    yocVar.E = null;
                    uoc uocVar = yocVar.r;
                    if (uocVar == null || !uocVar.hasSurface()) {
                        yocVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (yocVar.f) {
                        long j = yocVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = yocVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + yocVar.n;
                                    yocVar.h = j3;
                                    yocVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(yocVar.I) == 90 || Math.abs(yocVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (yocVar.F) {
                        f = yocVar.G;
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
                    yocVar.x.reset();
                    yocVar.x.preTranslate(0.5f, 0.5f);
                    yocVar.x.preRotate(yocVar.I);
                    yocVar.x.preScale(yocVar.H ? -1.0f : 1.0f, 1.0f);
                    yocVar.x.preScale(f3, f2);
                    yocVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                yocVar.s.a(videoFrame, yocVar.w, yocVar.x, yocVar.r.surfaceWidth(), yocVar.r.surfaceHeight(), z2, false);
                                uoc uocVar2 = yocVar.r;
                                EGLSurface eGLSurface2 = uocVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    uocVar2.c(eGLSurface2);
                                    yocVar.s.a(videoFrame, yocVar.w, yocVar.x, yocVar.r.surfaceWidth(), yocVar.r.surfaceHeight(), z2, true);
                                    yocVar.r.e(true);
                                    yocVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                yocVar.r.e(false);
                                if (!yocVar.a) {
                                    yocVar.a = true;
                                    gl.d3(new pbb((fsb) yocVar, (byte) 25));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", yocVar.b + "Error while drawing frame", e);
                                yocVar.w.d();
                                vrc vrcVar = yocVar.s;
                                urc urcVar = vrcVar.d;
                                urcVar.a = null;
                                int[] iArr = urcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    urcVar.b = null;
                                }
                                vrcVar.e = null;
                                yocVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    yocVar.d(z);
                    return;
                }
            default:
                uoc uocVar3 = yocVar.r;
                if (uocVar3 != null && uocVar3.hasSurface()) {
                    yocVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    yocVar.r.e(false);
                }
                uoc uocVar4 = yocVar.r;
                if (uocVar4 == null || (eGLSurface = uocVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                uocVar4.c(eGLSurface);
                yocVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                yocVar.r.e(true);
                yocVar.r.makeCurrent();
                return;
        }
    }
}
