// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z3a {
    public static final z3a b;
    public final iv5 a;

    static {
        uz8 uz8Var = new uz8((byte) 10);
        uz8Var.b = iv5.p(2, 1, 5);
        b = new z3a(uz8Var);
    }

    public z3a(uz8 uz8Var) {
        this.a = (iv5) uz8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z3a) && this.a.equals(((z3a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
