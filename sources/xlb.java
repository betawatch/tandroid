// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xlb implements op6 {
    public final MediaCodec a;
    public final ll6 b;

    public xlb(MediaCodec mediaCodec, ll6 ll6Var) {
        this.a = mediaCodec;
        this.b = ll6Var;
        if (Build.VERSION.SDK_INT < 35 || ll6Var == null) {
            return;
        }
        ll6Var.a(mediaCodec);
    }

    @Override // op6
    public final void a(int i, m53 m53Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, m53Var.i, j, i2);
    }

    @Override // op6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // op6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // op6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // op6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // op6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // op6
    public final void flush() {
        this.a.flush();
    }

    @Override // op6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // op6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // op6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // op6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // op6
    public final void h(nwb nwbVar) {
        nwbVar.run();
    }

    @Override // op6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // op6
    public final boolean j(eo3 eo3Var) {
        return false;
    }

    @Override // op6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // op6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // op6
    public final void m(fq6 fq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new nx(this, fq6Var, (byte) 1), handler);
    }

    @Override // op6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // op6
    public final void release() {
        ll6 ll6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && ll6Var != null) {
                ll6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && ll6Var != null) {
                ll6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // op6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
