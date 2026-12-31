// default package

import java.io.InputStream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x73 extends InputStream {
    public final t73 a;
    public final z73 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public x73(t73 t73Var, z73 z73Var) {
        this.a = t73Var;
        this.b = z73Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e) {
            return;
        }
        this.a.close();
        this.e = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        a7i.q(!this.e);
        boolean z = this.d;
        t73 t73Var = this.a;
        if (!z) {
            t73Var.open(this.b);
            this.d = true;
        }
        int read = t73Var.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
