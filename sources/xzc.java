// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xzc implements ib3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public xzc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // ib3
    public final void addTransferListener(olc olcVar) {
        this.a.addTransferListener(olcVar);
    }

    @Override // ib3
    public final void close() {
        this.a.close();
    }

    @Override // ib3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ib3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ib3
    public final long open(ob3 ob3Var) {
        nb3 a = ob3Var.a();
        a.e = ob3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // ab3
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
