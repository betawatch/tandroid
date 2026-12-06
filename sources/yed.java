// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yed {
    public final zo a;
    public final eb4 b;

    public /* synthetic */ yed(zo zoVar, eb4 eb4Var) {
        this.a = zoVar;
        this.b = eb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yed)) {
            return false;
        }
        yed yedVar = (yed) obj;
        return o3f.a(this.a, yedVar.a) && o3f.a(this.b, yedVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        et4 et4Var = new et4(this);
        et4Var.d(this.a, "key");
        et4Var.d(this.b, "feature");
        return et4Var.toString();
    }
}
