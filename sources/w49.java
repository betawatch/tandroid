// default package

import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w49 implements kx7, mx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c59 b;

    public /* synthetic */ w49(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override // kx7
    public final String d(int i) {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                return c59Var.P ? jh6.a0("MilesShort", null, 2131748154, Integer.valueOf(i)) : jh6.a0("KMetersShort", null, 2131748791, Integer.valueOf(i));
            default:
                if (!c59Var.P) {
                    if (i == 1) {
                        return jh6.a0("MetersShort", null, 2131748169, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return jh6.a0("MetersShort", null, 2131748169, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return jh6.a0("FootsShort", null, 2131750555, Integer.valueOf(ru7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return gp9.k(i, ".");
        }
    }

    @Override // mx7
    public final void i(ox7 ox7Var, int i) {
        c59 c59Var = this.b;
        try {
            c59Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        c59Var.c(true);
    }
}
