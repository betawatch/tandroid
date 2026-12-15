// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vm7 {
    public final fn7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final vm7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public vm7(vl4 vl4Var, fn7 fn7Var, int i, int i2, int i3, vm7 vm7Var, foc focVar) {
        this.a = fn7Var;
        this.b = i;
        fn7 fn7Var2 = fn7.h;
        int i4 = (fn7Var == fn7Var2 || vm7Var == null) ? i2 : vm7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = vm7Var;
        boolean z = false;
        int i5 = vm7Var != null ? vm7Var.f : 0;
        if ((fn7Var == fn7Var2 && vm7Var == null && i4 != 0) || (vm7Var != null && i4 != vm7Var.c)) {
            z = true;
        }
        i5 = (vm7Var == null || fn7Var != vm7Var.a || z) ? i5 + fn7Var.a(focVar) + 4 : i5;
        int ordinal = fn7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) vl4Var.b).substring(i, i3 + i).getBytes(((xv3) vl4Var.c).a[i2].charset()).length << 3;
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
