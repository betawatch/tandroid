// default package

import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc9 implements o48, q48 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd9 b;

    public /* synthetic */ wc9(bd9 bd9Var, byte b) {
        this.a = b;
        this.b = bd9Var;
    }

    @Override // o48
    public final String c(int i) {
        byte b = this.a;
        bd9 bd9Var = this.b;
        switch (b) {
            case 0:
                return bd9Var.S ? on6.a0("MilesShort", null, 2131748102, Integer.valueOf(i)) : on6.a0("KMetersShort", null, 2131748746, Integer.valueOf(i));
            default:
                if (!bd9Var.S) {
                    if (i == 1) {
                        return on6.a0("MetersShort", null, 2131748117, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return on6.a0("MetersShort", null, 2131748117, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return on6.a0("FootsShort", null, 2131750555, Integer.valueOf(v18.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return le9.l(i, ".");
        }
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        bd9 bd9Var = this.b;
        try {
            bd9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bd9Var.c(true);
    }
}
