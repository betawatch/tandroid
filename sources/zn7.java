// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zn7 {
    public final jo7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final zn7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public zn7(tm4 tm4Var, jo7 jo7Var, int i, int i2, int i3, zn7 zn7Var, fdf fdfVar) {
        this.a = jo7Var;
        this.b = i;
        jo7 jo7Var2 = jo7.h;
        int i4 = (jo7Var == jo7Var2 || zn7Var == null) ? i2 : zn7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = zn7Var;
        boolean z = false;
        int i5 = zn7Var != null ? zn7Var.f : 0;
        if ((jo7Var == jo7Var2 && zn7Var == null && i4 != 0) || (zn7Var != null && i4 != zn7Var.c)) {
            z = true;
        }
        i5 = (zn7Var == null || jo7Var != zn7Var.a || z) ? i5 + jo7Var.a(fdfVar) + 4 : i5;
        int ordinal = jo7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) tm4Var.c).substring(i, i3 + i).getBytes(((nw3) tm4Var.d).a[i2].charset()).length << 3;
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
