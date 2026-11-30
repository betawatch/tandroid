// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xhc implements q73 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public xhc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // q73
    public final void addTransferListener(m5c m5cVar) {
        this.a.addTransferListener(m5cVar);
    }

    @Override // q73
    public final void close() {
        this.a.close();
    }

    @Override // q73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // q73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // q73
    public final long open(w73 w73Var) {
        v73 a = w73Var.a();
        a.e = w73Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // i73
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
