// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z7g {
    public final tp a;
    public final tc4 b;

    public /* synthetic */ z7g(tp tpVar, tc4 tc4Var) {
        this.a = tpVar;
        this.b = tc4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z7g)) {
            return false;
        }
        z7g z7gVar = (z7g) obj;
        return kxh.a(this.a, z7gVar.a) && kxh.a(this.b, z7gVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        kf4 kf4Var = new kf4(this);
        kf4Var.r(this.a, "key");
        kf4Var.r(this.b, "feature");
        return kf4Var.toString();
    }
}
