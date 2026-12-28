// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zob implements et6 {
    public final MediaCodec a;
    public final dp6 b;

    public zob(MediaCodec mediaCodec, dp6 dp6Var) {
        this.a = mediaCodec;
        this.b = dp6Var;
        if (Build.VERSION.SDK_INT < 35 || dp6Var == null) {
            return;
        }
        dp6Var.a(mediaCodec);
    }

    @Override // et6
    public final void d(int i, d63 d63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, d63Var.i, j, i2);
    }

    @Override // et6
    public final void e(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // et6
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // et6
    public final void flush() {
        this.a.flush();
    }

    @Override // et6
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override // et6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // et6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // et6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // et6
    public final boolean h(ae3 ae3Var) {
        return false;
    }

    @Override // et6
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // et6
    public final int j() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // et6
    public final int k(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // et6
    public final void l(kme kmeVar) {
        kmeVar.run();
    }

    @Override // et6
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // et6
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // et6
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // et6
    public final void p(vt6 vt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new az(this, vt6Var, (byte) 1), handler);
    }

    @Override // et6
    public final void q(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // et6
    public final void release() {
        dp6 dp6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && dp6Var != null) {
                dp6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && dp6Var != null) {
                dp6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // et6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
