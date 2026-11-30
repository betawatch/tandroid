// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vh2 extends InputStream {
    public final t73 a;
    public final byte[] b = new byte[1];
    public long c;

    public vh2(t73 t73Var, z73 z73Var) {
        this.a = t73Var;
        try {
            this.c = t73Var.open(z73Var);
        } catch (IOException e) {
            llb.h(e);
            throw null;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) this.c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        t73 t73Var = this.a;
        byte[] bArr = this.b;
        int read = t73Var.read(bArr, 0, 1);
        this.c--;
        if (read == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int read = this.a.read(bArr, i, i2);
        this.c -= read;
        return read;
    }
}
