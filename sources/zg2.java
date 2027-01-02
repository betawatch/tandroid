// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zg2 extends InputStream {
    public final p63 a;
    public final byte[] b = new byte[1];
    public long c;

    public zg2(p63 p63Var, v63 v63Var) {
        this.a = p63Var;
        try {
            this.c = p63Var.open(v63Var);
        } catch (IOException e) {
            o7f.i(e);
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
        p63 p63Var = this.a;
        byte[] bArr = this.b;
        int read = p63Var.read(bArr, 0, 1);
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
