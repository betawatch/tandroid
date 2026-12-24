// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ysc implements x93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public ysc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // x93
    public final void addTransferListener(ufc ufcVar) {
        this.a.addTransferListener(ufcVar);
    }

    @Override // x93
    public final void close() {
        this.a.close();
    }

    @Override // x93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // x93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // x93
    public final long open(da3 da3Var) {
        ca3 a = da3Var.a();
        a.e = da3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // p93
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
