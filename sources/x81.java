// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x81 extends na {
    public a81 c;
    public k81 d;

    public final boolean equals(Object obj) {
        k81 k81Var;
        k81 k81Var2;
        a81 a81Var;
        a81 a81Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && x81.class == obj.getClass()) {
            x81 x81Var = (x81) obj;
            int i = this.a;
            if (i == x81Var.a) {
                if (i == 1 && (a81Var = this.c) != null && (a81Var2 = x81Var.c) != null) {
                    return a81Var.a == a81Var2.a;
                }
                if (i == 2 && (k81Var = this.d) != null && (k81Var2 = x81Var.d) != null) {
                    return Objects.equals(k81Var.a, k81Var2.a);
                }
            }
        }
        return false;
    }
}
