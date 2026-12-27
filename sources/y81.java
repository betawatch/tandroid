// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y81 extends na {
    public final q81 c;

    public y81(int i, q81 q81Var) {
        super(i, false);
        this.c = q81Var;
    }

    public final boolean equals(Object obj) {
        q81 q81Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || y81.class != obj.getClass()) {
            return false;
        }
        y81 y81Var = (y81) obj;
        if (this.a != y81Var.a) {
            return false;
        }
        q81 q81Var2 = this.c;
        return q81Var2 == null || (q81Var = y81Var.c) == null || q81Var2.a == q81Var.a;
    }
}
