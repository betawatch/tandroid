// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vl7 {
    public final fm7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final vl7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public vl7(hl4 hl4Var, fm7 fm7Var, int i, int i2, int i3, vl7 vl7Var, fmc fmcVar) {
        this.a = fm7Var;
        this.b = i;
        fm7 fm7Var2 = fm7.h;
        int i4 = (fm7Var == fm7Var2 || vl7Var == null) ? i2 : vl7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = vl7Var;
        boolean z = false;
        int i5 = vl7Var != null ? vl7Var.f : 0;
        if ((fm7Var == fm7Var2 && vl7Var == null && i4 != 0) || (vl7Var != null && i4 != vl7Var.c)) {
            z = true;
        }
        i5 = (vl7Var == null || fm7Var != vl7Var.a || z) ? i5 + fm7Var.a(fmcVar) + 4 : i5;
        int ordinal = fm7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) hl4Var.b).substring(i, i3 + i).getBytes(((hv3) hl4Var.c).a[i2].charset()).length << 3;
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
