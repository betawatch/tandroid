// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wy9 {
    public static final wy9 b;
    public final er5 a;

    static {
        d39 d39Var = new d39((byte) 8);
        d39Var.b = er5.p(2, 1, 5);
        b = new wy9(d39Var);
    }

    public wy9(d39 d39Var) {
        this.a = (er5) d39Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof wy9) && this.a.equals(((wy9) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
