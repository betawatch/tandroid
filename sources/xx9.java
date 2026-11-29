// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xx9 {
    public static final xx9 b;
    public final wq5 a;

    static {
        e29 e29Var = new e29((byte) 8);
        e29Var.b = wq5.p(2, 1, 5);
        b = new xx9(e29Var);
    }

    public xx9(e29 e29Var) {
        this.a = (wq5) e29Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xx9) && this.a.equals(((xx9) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
