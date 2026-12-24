// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z5a {
    public static final z5a b;
    public final xv5 a;

    static {
        oq9 oq9Var = new oq9((byte) 4);
        oq9Var.b = xv5.p(2, 1, 5);
        b = new z5a(oq9Var);
    }

    public z5a(oq9 oq9Var) {
        this.a = (xv5) oq9Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z5a) && this.a.equals(((z5a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
