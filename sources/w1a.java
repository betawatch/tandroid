// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w1a {
    public static final w1a b;
    public final dt5 a;

    static {
        ct8 ct8Var = new ct8((byte) 11);
        ct8Var.b = dt5.p(2, 1, 5);
        b = new w1a(ct8Var);
    }

    public w1a(ct8 ct8Var) {
        this.a = (dt5) ct8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w1a) && this.a.equals(((w1a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
