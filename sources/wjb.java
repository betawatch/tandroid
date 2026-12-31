// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wjb implements oq6 {
    public final MediaCodec a;
    public final hm6 b;

    public wjb(MediaCodec mediaCodec, hm6 hm6Var) {
        this.a = mediaCodec;
        this.b = hm6Var;
        if (Build.VERSION.SDK_INT < 35 || hm6Var == null) {
            return;
        }
        hm6Var.a(mediaCodec);
    }

    @Override // oq6
    public final void a(int i, p43 p43Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, p43Var.i, j, i2);
    }

    @Override // oq6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // oq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // oq6
    public final boolean d(b93 b93Var) {
        return false;
    }

    @Override // oq6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // oq6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // oq6
    public final void flush() {
        this.a.flush();
    }

    @Override // oq6
    public final int g() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // oq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // oq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // oq6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // oq6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // oq6
    public final void i(eye eyeVar) {
        eyeVar.run();
    }

    @Override // oq6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // oq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // oq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // oq6
    public final void m(fr6 fr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new wy(this, fr6Var, (byte) 1), handler);
    }

    @Override // oq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // oq6
    public final void release() {
        hm6 hm6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && hm6Var != null) {
                hm6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && hm6Var != null) {
                hm6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // oq6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
