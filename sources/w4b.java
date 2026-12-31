// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w4b implements t73 {
    public final t73 a;
    public long b;
    public Uri c;
    public Map d;

    public w4b(t73 t73Var) {
        t73Var.getClass();
        this.a = t73Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // t73
    public final void addTransferListener(l9f l9fVar) {
        l9fVar.getClass();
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
