// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wm7 {
    public final gn7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final wm7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public wm7(wl4 wl4Var, gn7 gn7Var, int i, int i2, int i3, wm7 wm7Var, hoc hocVar) {
        this.a = gn7Var;
        this.b = i;
        gn7 gn7Var2 = gn7.h;
        int i4 = (gn7Var == gn7Var2 || wm7Var == null) ? i2 : wm7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = wm7Var;
        boolean z = false;
        int i5 = wm7Var != null ? wm7Var.f : 0;
        if ((gn7Var == gn7Var2 && wm7Var == null && i4 != 0) || (wm7Var != null && i4 != wm7Var.c)) {
            z = true;
        }
        i5 = (wm7Var == null || gn7Var != wm7Var.a || z) ? i5 + gn7Var.a(hocVar) + 4 : i5;
        int ordinal = gn7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) wl4Var.b).substring(i, i3 + i).getBytes(((yv3) wl4Var.c).a[i2].charset()).length << 3;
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
