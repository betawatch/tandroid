// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yz9 {
    public static final yz9 b;
    public final bs5 a;

    static {
        qu8 qu8Var = new qu8((byte) 10);
        qu8Var.b = bs5.p(2, 1, 5);
        b = new yz9(qu8Var);
    }

    public yz9(qu8 qu8Var) {
        this.a = (bs5) qu8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yz9) && this.a.equals(((yz9) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
