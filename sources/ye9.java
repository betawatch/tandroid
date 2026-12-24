// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ye9 extends na {
    public final vf9 c;

    public ye9(int i, vf9 vf9Var) {
        super(i, false);
        this.c = vf9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ye9.class == obj.getClass()) {
            ye9 ye9Var = (ye9) obj;
            int i = this.a;
            int i2 = ye9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                vf9 vf9Var = this.c;
                return vf9Var != null && vf9Var.equals(ye9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
