// default package

import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y19 implements rv7, tv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a29 b;

    public /* synthetic */ y19(a29 a29Var, byte b) {
        this.a = b;
        this.b = a29Var;
    }

    @Override // rv7
    public final String b(int i) {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 0:
                return a29Var.S ? rf6.a0("MilesShort", null, 2131748028, Integer.valueOf(i)) : rf6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!a29Var.S) {
                    if (i == 1) {
                        return rf6.a0("MetersShort", null, 2131748043, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return rf6.a0("MetersShort", null, 2131748043, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return rf6.a0("FootsShort", null, 2131750519, Integer.valueOf(ws7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return loa.k(i, ".");
        }
    }

    @Override // tv7
    public final void f(vv7 vv7Var, int i) {
        a29 a29Var = this.b;
        try {
            a29Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        a29Var.c(true);
    }
}
