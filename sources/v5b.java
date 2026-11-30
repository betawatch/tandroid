// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v5b implements t73 {
    public final t73 a;
    public long b;
    public Uri c;
    public Map d;

    public v5b(t73 t73Var) {
        t73Var.getClass();
        this.a = t73Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // t73
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        this.a.addTransferListener(t6cVar);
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
        t73 t73Var = this.a;
        this.c = z73Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return t73Var.open(z73Var);
        } finally {
            Uri uri = t73Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = t73Var.getResponseHeaders();
        }
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
