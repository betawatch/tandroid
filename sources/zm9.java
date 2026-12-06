// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class zm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en9 b;

    public /* synthetic */ zm9(en9 en9Var, byte b) {
        this.a = b;
        this.b = en9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                cq9 cq9Var = en9Var.M2;
                if (cq9Var != null && en9Var.g2 != null) {
                    en9Var.N2 = true;
                    cq9Var.b().a.m(false);
                    try {
                        en9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((oo9) en9Var.g2).a(en9Var, en9Var.M2, true);
                    break;
                }
                break;
            case 1:
                en9Var.L();
                break;
            default:
                en9Var.Q();
                break;
        }
    }
}
