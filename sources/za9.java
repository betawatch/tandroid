// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class za9 extends ma {
    public final wb9 c;

    public za9(int i, wb9 wb9Var) {
        super(i, false);
        this.c = wb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && za9.class == obj.getClass()) {
            za9 za9Var = (za9) obj;
            int i = this.a;
            int i2 = za9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                wb9 wb9Var = this.c;
                return wb9Var != null && wb9Var.equals(za9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
