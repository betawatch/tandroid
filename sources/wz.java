// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wz implements m07 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object n = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public c1 c;
    public final AtomicReference d;
    public final nw2 e;
    public boolean f;

    public wz(MediaCodec mediaCodec, HandlerThread handlerThread) {
        nw2 nw2Var = new nw2();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = nw2Var;
        this.d = new AtomicReference();
    }

    public static vz a() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new vz();
            }
            return (vz) arrayDeque.removeFirst();
        }
    }

    public static void b(vz vzVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(vzVar);
        }
    }

    @Override // m07
    public final void c(int i, i93 i93Var, long j, int i2) {
        i1();
        vz a = a();
        a.a = i;
        a.b = 0;
        a.d = j;
        a.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = a.c;
        cryptoInfo.numSubSamples = i93Var.f;
        int[] iArr = i93Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = i93Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = i93Var.b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = i93Var.a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = i93Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(i93Var.g, i93Var.h));
        }
        c1 c1Var = this.c;
        String str = ayc.a;
        c1Var.obtainMessage(2, a).sendToTarget();
    }

    @Override // m07
    public final void e(int i, int i2, int i3, long j) {
        i1();
        vz a = a();
        a.a = i;
        a.b = i2;
        a.d = j;
        a.e = i3;
        c1 c1Var = this.c;
        String str = ayc.a;
        c1Var.obtainMessage(1, a).sendToTarget();
    }

    @Override // m07
    public final void flush() {
        if (this.f) {
            try {
                c1 c1Var = this.c;
                c1Var.getClass();
                c1Var.removeCallbacksAndMessages(null);
                nw2 nw2Var = this.e;
                nw2Var.d();
                c1 c1Var2 = this.c;
                c1Var2.getClass();
                c1Var2.obtainMessage(3).sendToTarget();
                nw2Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                vga.q(e);
            }
        }
    }

    @Override // m07
    public final void i1() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // m07
    public final void setParameters(Bundle bundle) {
        i1();
        c1 c1Var = this.c;
        String str = ayc.a;
        c1Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // m07
    public final void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // m07
    public final void start() {
        if (this.f) {
            return;
        }
        HandlerThread handlerThread = this.b;
        handlerThread.start();
        this.c = new c1(this, handlerThread.getLooper(), (byte) 1);
        this.f = true;
    }
}
