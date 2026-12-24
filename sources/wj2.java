// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wj2 extends InputStream {
    public final x93 a;
    public final byte[] b = new byte[1];
    public long c;

    public wj2(x93 x93Var, da3 da3Var) {
        this.a = x93Var;
        try {
            this.c = x93Var.open(da3Var);
        } catch (IOException e) {
            cub.c(e);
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
        x93 x93Var = this.a;
        byte[] bArr = this.b;
        int read = x93Var.read(bArr, 0, 1);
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
