// default package

import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y59 implements hy7, jy7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d69 b;

    public /* synthetic */ y59(d69 d69Var, byte b) {
        this.a = b;
        this.b = d69Var;
    }

    @Override // hy7
    public final String c(int i) {
        byte b = this.a;
        d69 d69Var = this.b;
        switch (b) {
            case 0:
                return d69Var.P ? fi6.a0("MilesShort", null, 2131748138, Integer.valueOf(i)) : fi6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (!d69Var.P) {
                    if (i == 1) {
                        return fi6.a0("MetersShort", null, 2131748153, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return fi6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return fi6.a0("FootsShort", null, 2131750555, Integer.valueOf(ov7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return ms9.j(i, ".");
        }
    }

    @Override // jy7
    public final void k(ly7 ly7Var, int i) {
        d69 d69Var = this.b;
        try {
            d69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        d69Var.c(true);
    }
}
