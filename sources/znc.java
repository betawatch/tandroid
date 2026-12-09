// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class znc implements q93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public znc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // q93
    public final void addTransferListener(hbc hbcVar) {
        this.a.addTransferListener(hbcVar);
    }

    @Override // q93
    public final void close() {
        this.a.close();
    }

    @Override // q93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // q93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // q93
    public final long open(w93 w93Var) {
        v93 a = w93Var.a();
        a.e = w93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // i93
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
