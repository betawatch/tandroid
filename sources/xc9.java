// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xc9 extends na {
    public final ud9 c;

    public xc9(int i, ud9 ud9Var) {
        super(i, false);
        this.c = ud9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xc9.class == obj.getClass()) {
            xc9 xc9Var = (xc9) obj;
            int i = this.a;
            int i2 = xc9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                ud9 ud9Var = this.c;
                return ud9Var != null && ud9Var.equals(xc9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
