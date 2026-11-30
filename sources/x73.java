// default package

import java.io.InputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        u0f.p(!this.e);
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
