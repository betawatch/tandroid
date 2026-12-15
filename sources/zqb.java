// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zqb implements ct6 {
    public final MediaCodec a;
    public final ap6 b;

    public zqb(MediaCodec mediaCodec, ap6 ap6Var) {
        this.a = mediaCodec;
        this.b = ap6Var;
        if (Build.VERSION.SDK_INT < 35 || ap6Var == null) {
            return;
        }
        ap6Var.a(mediaCodec);
    }

    @Override // ct6
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override // ct6
    public final void flush() {
        this.a.flush();
    }

    @Override // ct6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // ct6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // ct6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // ct6
    public final void j(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // ct6
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // ct6
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override // ct6
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // ct6
    public final int n() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // ct6
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // ct6
    public final boolean p(w64 w64Var) {
        return false;
    }

    @Override // ct6
    public final void q(s1c s1cVar) {
        s1cVar.run();
    }

    @Override // ct6
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // ct6
    public final void release() {
        ap6 ap6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && ap6Var != null) {
                ap6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && ap6Var != null) {
                ap6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // ct6
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // ct6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // ct6
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // ct6
    public final void u(tt6 tt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, tt6Var, (byte) 1), handler);
    }

    @Override // ct6
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
