// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ym7 {
    public final in7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ym7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public ym7(wl4 wl4Var, in7 in7Var, int i, int i2, int i3, ym7 ym7Var, koc kocVar) {
        this.a = in7Var;
        this.b = i;
        in7 in7Var2 = in7.h;
        int i4 = (in7Var == in7Var2 || ym7Var == null) ? i2 : ym7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = ym7Var;
        boolean z = false;
        int i5 = ym7Var != null ? ym7Var.f : 0;
        if ((in7Var == in7Var2 && ym7Var == null && i4 != 0) || (ym7Var != null && i4 != ym7Var.c)) {
            z = true;
        }
        i5 = (ym7Var == null || in7Var != ym7Var.a || z) ? i5 + in7Var.a(kocVar) + 4 : i5;
        int ordinal = in7Var.ordinal();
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
