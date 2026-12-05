// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wk7 {
    public final gl7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final wk7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public wk7(bl4 bl4Var, gl7 gl7Var, int i, int i2, int i3, wk7 wk7Var, nlc nlcVar) {
        this.a = gl7Var;
        this.b = i;
        gl7 gl7Var2 = gl7.h;
        int i4 = (gl7Var == gl7Var2 || wk7Var == null) ? i2 : wk7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = wk7Var;
        boolean z = false;
        int i5 = wk7Var != null ? wk7Var.f : 0;
        if ((gl7Var == gl7Var2 && wk7Var == null && i4 != 0) || (wk7Var != null && i4 != wk7Var.c)) {
            z = true;
        }
        i5 = (wk7Var == null || gl7Var != wk7Var.a || z) ? i5 + gl7Var.a(nlcVar) + 4 : i5;
        int ordinal = gl7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) bl4Var.b).substring(i, i3 + i).getBytes(((bv3) bl4Var.c).a[i2].charset()).length << 3;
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
