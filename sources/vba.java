// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vba {
    public static final vba b;
    public final g06 a;

    static {
        d99 d99Var = new d99((byte) 9);
        d99Var.b = g06.p(2, 1, 5);
        b = new vba(d99Var);
    }

    public vba(d99 d99Var) {
        this.a = (g06) d99Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vba) && this.a.equals(((vba) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
