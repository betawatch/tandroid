// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ybb implements ca3 {
    public final ca3 a;
    public long b;
    public Uri c;
    public Map d;

    public ybb(ca3 ca3Var) {
        ca3Var.getClass();
        this.a = ca3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // ca3
    public final void addTransferListener(ddc ddcVar) {
        ddcVar.getClass();
        this.a.addTransferListener(ddcVar);
    }

    @Override // ca3
    public final void close() {
        this.a.close();
    }

    @Override // ca3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // ca3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // ca3
    public final long open(ia3 ia3Var) {
        ca3 ca3Var = this.a;
        this.c = ia3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return ca3Var.open(ia3Var);
        } finally {
            Uri uri = ca3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = ca3Var.getResponseHeaders();
        }
    }

    @Override // u93
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
