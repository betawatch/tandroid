// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xmc implements g93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public xmc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // g93
    public final void addTransferListener(hac hacVar) {
        this.a.addTransferListener(hacVar);
    }

    @Override // g93
    public final void close() {
        this.a.close();
    }

    @Override // g93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // g93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // g93
    public final long open(m93 m93Var) {
        l93 a = m93Var.a();
        a.e = m93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
