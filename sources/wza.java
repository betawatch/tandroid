// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wza implements p63 {
    public final p63 a;
    public long b;
    public Uri c;
    public Map d;

    public wza(p63 p63Var) {
        p63Var.getClass();
        this.a = p63Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        m9fVar.getClass();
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
        p63 p63Var = this.a;
        this.c = v63Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return p63Var.open(v63Var);
        } finally {
            Uri uri = p63Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = p63Var.getResponseHeaders();
        }
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
