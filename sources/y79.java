// default package

import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y79 implements qz7, sz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d89 b;

    public /* synthetic */ y79(d89 d89Var, byte b) {
        this.a = b;
        this.b = d89Var;
    }

    @Override // qz7
    public final String c(int i) {
        byte b = this.a;
        d89 d89Var = this.b;
        switch (b) {
            case 0:
                return d89Var.P ? wi6.a0("MilesShort", null, 2131748089, Integer.valueOf(i)) : wi6.a0("KMetersShort", null, 2131748733, Integer.valueOf(i));
            default:
                if (!d89Var.P) {
                    if (i == 1) {
                        return wi6.a0("MetersShort", null, 2131748104, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return wi6.a0("MetersShort", null, 2131748104, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return wi6.a0("FootsShort", null, 2131750552, Integer.valueOf(xw7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return nu9.k(i, ".");
        }
    }

    @Override // sz7
    public final void e(uz7 uz7Var, int i) {
        d89 d89Var = this.b;
        try {
            d89Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        d89Var.c(true);
    }
}
