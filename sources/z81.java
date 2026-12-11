// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z81 extends ma {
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
