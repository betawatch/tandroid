// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yl5 {
    public final or4 a;
    public final String b;
    public final String c;

    public yl5(or4 or4Var, String str, String str2) {
        nr4 a = or4Var.a();
        a.a = null;
        a.l = null;
        this.a = new or4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yl5)) {
            return false;
        }
        yl5 yl5Var = (yl5) obj;
        return this.a.equals(yl5Var.a) && Objects.equals(this.b, yl5Var.b) && Objects.equals(this.c, yl5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
