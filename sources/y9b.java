// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y9b {
    public final int a;
    public final long b;
    public final Uri c;
    public final ys5 d;
    public final ys5 e;

    public y9b(int i, long j, Uri uri, ig9 ig9Var, ig9 ig9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = ys5.q(ig9Var);
        this.e = ys5.q(ig9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9b)) {
            return false;
        }
        y9b y9bVar = (y9b) obj;
        return this.a == y9bVar.a && this.b == y9bVar.b && Objects.equals(this.c, y9bVar.c) && Objects.equals(this.d, y9bVar.d) && Objects.equals(this.e, y9bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
