// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z81 extends na {
    public c81 c;
    public l81 d;

    public final boolean equals(Object obj) {
        l81 l81Var;
        l81 l81Var2;
        c81 c81Var;
        c81 c81Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && z81.class == obj.getClass()) {
            z81 z81Var = (z81) obj;
            int i = this.a;
            if (i == z81Var.a) {
                if (i == 1 && (c81Var = this.c) != null && (c81Var2 = z81Var.c) != null) {
                    return c81Var.a == c81Var2.a;
                }
                if (i == 2 && (l81Var = this.d) != null && (l81Var2 = z81Var.d) != null) {
                    return Objects.equals(l81Var.a, l81Var2.a);
                }
            }
        }
        return false;
    }
}
