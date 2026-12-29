// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vbb implements i93 {
    public final i93 a;
    public long b;
    public Uri c;
    public Map d;

    public vbb(i93 i93Var) {
        i93Var.getClass();
        this.a = i93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // i93
    public final void addTransferListener(b1f b1fVar) {
        b1fVar.getClass();
        this.a.addTransferListener(b1fVar);
    }

    @Override // i93
    public final void close() {
        this.a.close();
    }

    @Override // i93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // i93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // i93
    public final long open(o93 o93Var) {
        i93 i93Var = this.a;
        this.c = o93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return i93Var.open(o93Var);
        } finally {
            Uri uri = i93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = i93Var.getResponseHeaders();
        }
    }

    @Override // a93
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
