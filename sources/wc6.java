// default package

import android.os.SystemClock;
import java.io.InputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wc6 extends InputStream {
    public final InputStream a;
    public final /* synthetic */ InputStream b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ String d;

    public wc6(InputStream inputStream, long[] jArr, String str) {
        this.b = inputStream;
        this.c = jArr;
        this.d = str;
        this.a = inputStream;
    }

    public final void a(int i) {
        long[] jArr = this.c;
        long j = jArr[0] + i;
        jArr[0] = j;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - xc6.l > 120) {
            xc6.l = elapsedRealtime;
            pm.h3(new vc6((byte) 1, j, this.d));
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        int read = this.a.read();
        if (read >= 0) {
            a(1);
        }
        return read;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read > 0) {
            a(read);
        }
        return read;
    }
}
