// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xnf implements t73 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public xnf(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // t73
    public final void addTransferListener(l9f l9fVar) {
        this.a.addTransferListener(l9fVar);
    }

    @Override // t73
    public final void close() {
        this.a.close();
    }

    @Override // t73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // t73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // t73
    public final long open(z73 z73Var) {
        y73 a = z73Var.a();
        a.e = z73Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
