// default package

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wnf implements p63 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public wnf(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        this.a.addTransferListener(m9fVar);
    }

    @Override // p63
    public final void close() {
        this.a.close();
    }

    @Override // p63
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // p63
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // p63
    public final long open(v63 v63Var) {
        u63 a = v63Var.a();
        a.e = v63Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
