// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ybf implements h93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public ybf(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // h93
    public final void addTransferListener(yxe yxeVar) {
        this.a.addTransferListener(yxeVar);
    }

    @Override // h93
    public final void close() {
        this.a.close();
    }

    @Override // h93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // h93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // h93
    public final long open(n93 n93Var) {
        m93 a = n93Var.a();
        a.e = n93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
