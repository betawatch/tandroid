// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yo5 implements t73 {
    public final t73 a;
    public final int b;
    public final b19 c;
    public final byte[] d;
    public int e;

    public yo5(t73 t73Var, int i, b19 b19Var) {
        a7i.f(i > 0);
        this.a = t73Var;
        this.b = i;
        this.c = b19Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // t73
    public final void addTransferListener(l9f l9fVar) {
        l9fVar.getClass();
        this.a.addTransferListener(l9fVar);
    }

    @Override // t73
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // t73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // t73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // t73
    public final long open(z73 z73Var) {
        throw new UnsupportedOperationException();
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        t73 t73Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (t73Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & ws7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = t73Var.read(bArr3, i4, i6);
                        if (read != -1) {
                            i4 += read;
                            i6 -= read;
                        }
                    }
                    while (true) {
                        if (i5 <= 0) {
                            break;
                        }
                        if (bArr3[i5 - 1] == 0) {
                            i5--;
                        } else {
                            h48 h48Var = new h48(i5, bArr3);
                            b19 b19Var = this.c;
                            long max = !b19Var.y ? b19Var.s : Math.max(b19Var.H.n(true), b19Var.s);
                            int a = h48Var.a();
                            m8f m8fVar = b19Var.x;
                            m8fVar.getClass();
                            m8fVar.e(a, h48Var);
                            m8fVar.a(max, 1, a, 0, null);
                            b19Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = t73Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
