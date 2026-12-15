// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xbb implements ca3 {
    public final ca3 a;
    public long b;
    public Uri c;
    public Map d;

    public xbb(ca3 ca3Var) {
        ca3Var.getClass();
        this.a = ca3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // ca3
    public final void addTransferListener(bdc bdcVar) {
        bdcVar.getClass();
        this.a.addTransferListener(bdcVar);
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
