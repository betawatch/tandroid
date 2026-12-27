// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xt7 {
    public final hu7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final xt7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public xt7(mq4 mq4Var, hu7 hu7Var, int i, int i2, int i3, xt7 xt7Var, bje bjeVar) {
        this.a = hu7Var;
        this.b = i;
        hu7 hu7Var2 = hu7.h;
        int i4 = (hu7Var == hu7Var2 || xt7Var == null) ? i2 : xt7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = xt7Var;
        boolean z = false;
        int i5 = xt7Var != null ? xt7Var.f : 0;
        if ((hu7Var == hu7Var2 && xt7Var == null && i4 != 0) || (xt7Var != null && i4 != xt7Var.c)) {
            z = true;
        }
        i5 = (xt7Var == null || hu7Var != xt7Var.a || z) ? i5 + hu7Var.a(bjeVar) + 4 : i5;
        int ordinal = hu7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) mq4Var.b).substring(i, i3 + i).getBytes(((nz3) mq4Var.c).a[i2].charset()).length << 3;
                if (z) {
                    i5 += 12;
                }
            } else if (ordinal == 6) {
                i5 += 13;
            }
        } else {
            i5 += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = i5;
    }
}
