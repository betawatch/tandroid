// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zkb {
    public final int a;
    public final long b;
    public final Uri c;
    public final x06 d;
    public final x06 e;

    public zkb(int i, long j, Uri uri, zp9 zp9Var, zp9 zp9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = x06.q(zp9Var);
        this.e = x06.q(zp9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkb)) {
            return false;
        }
        zkb zkbVar = (zkb) obj;
        return this.a == zkbVar.a && this.b == zkbVar.b && Objects.equals(this.c, zkbVar.c) && Objects.equals(this.d, zkbVar.d) && Objects.equals(this.e, zkbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
