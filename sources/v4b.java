// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v4b implements p83 {
    public final p83 a;
    public long b;
    public Uri c;
    public Map d;

    public v4b(p83 p83Var) {
        p83Var.getClass();
        this.a = p83Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // p83
    public final void addTransferListener(w5c w5cVar) {
        w5cVar.getClass();
        this.a.addTransferListener(w5cVar);
    }

    @Override // p83
    public final void close() {
        this.a.close();
    }

    @Override // p83
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // p83
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // p83
    public final long open(v83 v83Var) {
        p83 p83Var = this.a;
        this.c = v83Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return p83Var.open(v83Var);
        } finally {
            Uri uri = p83Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = p83Var.getResponseHeaders();
        }
    }

    @Override // h83
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
