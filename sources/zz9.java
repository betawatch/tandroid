// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class zz9 {
    public static final zz9 b;
    public final as5 a;

    static {
        ru8 ru8Var = new ru8((byte) 10);
        ru8Var.b = as5.p(2, 1, 5);
        b = new zz9(ru8Var);
    }

    public zz9(ru8 ru8Var) {
        this.a = (as5) ru8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zz9) && this.a.equals(((zz9) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
