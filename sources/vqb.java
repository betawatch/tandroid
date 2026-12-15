// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vqb implements bt6 {
    public final MediaCodec a;
    public final zo6 b;

    public vqb(MediaCodec mediaCodec, zo6 zo6Var) {
        this.a = mediaCodec;
        this.b = zo6Var;
        if (Build.VERSION.SDK_INT < 35 || zo6Var == null) {
            return;
        }
        zo6Var.a(mediaCodec);
    }

    @Override // bt6
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override // bt6
    public final void flush() {
        this.a.flush();
    }

    @Override // bt6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // bt6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // bt6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // bt6
    public final void j(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // bt6
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // bt6
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override // bt6
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // bt6
    public final int n() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // bt6
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // bt6
    public final boolean p(v64 v64Var) {
        return false;
    }

    @Override // bt6
    public final void q(q1c q1cVar) {
        q1cVar.run();
    }

    @Override // bt6
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // bt6
    public final void release() {
        zo6 zo6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && zo6Var != null) {
                zo6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && zo6Var != null) {
                zo6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // bt6
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // bt6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // bt6
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // bt6
    public final void u(st6 st6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, st6Var, (byte) 1), handler);
    }

    @Override // bt6
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
