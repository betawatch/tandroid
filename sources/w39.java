// default package

import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w39 implements sw7, uw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c49 b;

    public /* synthetic */ w39(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override // sw7
    public final String d(int i) {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                return c49Var.P ? fg6.a0("MilesShort", null, 2131748171, Integer.valueOf(i)) : fg6.a0("KMetersShort", null, 2131748808, Integer.valueOf(i));
            default:
                if (!c49Var.P) {
                    if (i == 1) {
                        return fg6.a0("MetersShort", null, 2131748186, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return fg6.a0("MetersShort", null, 2131748186, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return fg6.a0("FootsShort", null, 2131750554, Integer.valueOf(yt7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return to9.k(i, ".");
        }
    }

    @Override // uw7
    public final void h(ww7 ww7Var, int i) {
        c49 c49Var = this.b;
        try {
            c49Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        c49Var.c(true);
    }
}
