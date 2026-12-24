// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ylb {
    public final int a;
    public final long b;
    public final Uri c;
    public final b16 d;
    public final b16 e;

    public ylb(int i, long j, Uri uri, zq9 zq9Var, zq9 zq9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = b16.q(zq9Var);
        this.e = b16.q(zq9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ylb)) {
            return false;
        }
        ylb ylbVar = (ylb) obj;
        return this.a == ylbVar.a && this.b == ylbVar.b && Objects.equals(this.c, ylbVar.c) && Objects.equals(this.d, ylbVar.d) && Objects.equals(this.e, ylbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
