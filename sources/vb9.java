// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vb9 extends ma {
    public final sc9 c;

    public vb9(int i, sc9 sc9Var) {
        super(i, false);
        this.c = sc9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vb9.class == obj.getClass()) {
            vb9 vb9Var = (vb9) obj;
            int i = this.a;
            int i2 = vb9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                sc9 sc9Var = this.c;
                return sc9Var != null && sc9Var.equals(vb9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
