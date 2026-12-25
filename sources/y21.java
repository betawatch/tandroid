// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class y21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a31 b;

    public /* synthetic */ y21(a31 a31Var, byte b) {
        this.a = b;
        this.b = a31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        a31 a31Var = this.b;
        switch (b) {
            case 0:
                a31Var.u = true;
                a31Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = a31Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    a31Var.n = null;
                }
                a31Var.m = -1L;
                a31Var.r.clear();
                MediaCodec mediaCodec = a31Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    a31Var.g.release();
                    a31Var.g = null;
                }
                a31Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = a31Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    a31Var.d.dispose();
                    a31Var.d = null;
                }
                Surface surface = a31Var.e;
                if (surface != null) {
                    surface.release();
                    a31Var.e = null;
                }
                a31Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    a31Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    a31Var.e = new Surface(a31Var.d.getSurfaceTexture());
                    a31Var.d.startListening(new z21(a31Var, b2));
                    return;
                } catch (Throwable th) {
                    a31Var.v.b(a31Var.a, th);
                    return;
                }
            default:
                a31Var.t = false;
                if (a31Var.u || a31Var.e == null) {
                    return;
                }
                try {
                    a31Var.a();
                    if (a31Var.f.isEmpty() || a31Var.t || a31Var.u) {
                        return;
                    }
                    a31Var.t = true;
                    a31Var.c.postDelayed(new y21(a31Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    a31Var.v.b(a31Var.a, th2);
                    return;
                }
        }
    }
}
