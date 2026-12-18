// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wy implements bz6 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object n = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public c1 c;
    public final AtomicReference d;
    public final kv2 e;
    public boolean f;

    public wy(MediaCodec mediaCodec, HandlerThread handlerThread) {
        kv2 kv2Var = new kv2();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = kv2Var;
        this.d = new AtomicReference();
    }

    public static vy a() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new vy();
            }
            return (vy) arrayDeque.removeFirst();
        }
    }

    public static void b(vy vyVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(vyVar);
        }
    }

    @Override // bz6
    public final void c(int i, e83 e83Var, long j, int i2) {
        s0();
        vy a = a();
        a.a = i;
        a.b = 0;
        a.d = j;
        a.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = a.c;
        cryptoInfo.numSubSamples = e83Var.f;
        int[] iArr = e83Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = e83Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = e83Var.b;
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
        byte[] bArr3 = e83Var.a;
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
        cryptoInfo.mode = e83Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(e83Var.g, e83Var.h));
        }
        c1 c1Var = this.c;
        String str = ovc.a;
        c1Var.obtainMessage(2, a).sendToTarget();
    }

    @Override // bz6
    public final void f(int i, int i2, int i3, long j) {
        s0();
        vy a = a();
        a.a = i;
        a.b = i2;
        a.d = j;
        a.e = i3;
        c1 c1Var = this.c;
        String str = ovc.a;
        c1Var.obtainMessage(1, a).sendToTarget();
    }

    @Override // bz6
    public final void flush() {
        if (this.f) {
            try {
                c1 c1Var = this.c;
                c1Var.getClass();
                c1Var.removeCallbacksAndMessages(null);
                kv2 kv2Var = this.e;
                kv2Var.d();
                c1 c1Var2 = this.c;
                c1Var2.getClass();
                c1Var2.obtainMessage(3).sendToTarget();
                kv2Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                ffa.o(e);
            }
        }
    }

    @Override // bz6
    public final void s0() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // bz6
    public final void setParameters(Bundle bundle) {
        s0();
        c1 c1Var = this.c;
        String str = ovc.a;
        c1Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // bz6
    public final void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // bz6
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
