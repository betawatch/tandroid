// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yje implements dc3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public yje(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // dc3
    public final void addTransferListener(k5e k5eVar) {
        this.a.addTransferListener(k5eVar);
    }

    @Override // dc3
    public final void close() {
        this.a.close();
    }

    @Override // dc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // dc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // dc3
    public final long open(jc3 jc3Var) {
        ic3 a = jc3Var.a();
        a.e = jc3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
