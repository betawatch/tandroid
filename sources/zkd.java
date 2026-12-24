// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zkd {
    public final hp a;
    public final vb4 b;

    public /* synthetic */ zkd(hp hpVar, vb4 vb4Var) {
        this.a = hpVar;
        this.b = vb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zkd)) {
            return false;
        }
        zkd zkdVar = (zkd) obj;
        return p9f.a(this.a, zkdVar.a) && p9f.a(this.b, zkdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        xq4 xq4Var = new xq4(this);
        xq4Var.l(this.a, "key");
        xq4Var.l(this.b, "feature");
        return xq4Var.toString();
    }
}
