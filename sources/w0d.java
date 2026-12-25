// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w0d implements kc3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public w0d(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // kc3
    public final void addTransferListener(kmc kmcVar) {
        this.a.addTransferListener(kmcVar);
    }

    @Override // kc3
    public final void close() {
        this.a.close();
    }

    @Override // kc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // kc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // kc3
    public final long open(qc3 qc3Var) {
        pc3 a = qc3Var.a();
        a.e = qc3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // cc3
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
