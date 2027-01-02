// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai6 b;

    public /* synthetic */ zh6(ai6 ai6Var, byte b) {
        this.a = b;
        this.b = ai6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai6 ai6Var = this.b;
        switch (b) {
            case 0:
                bi6 bi6Var = ai6Var.d;
                if (ai6Var.b) {
                    boolean z = bi6Var.Q;
                    n39 n39Var = bi6Var.P;
                    ti1 ti1Var = bi6Var.n;
                    if (z && System.currentTimeMillis() - ai6Var.a >= 10000) {
                        ti1Var.setAnimation(n39Var);
                        n39Var.J(0, false, false);
                        n39Var.v0 = new zh6(ai6Var, (byte) 1);
                        ti1Var.d();
                        ai6Var.a = System.currentTimeMillis();
                    }
                    ti1Var.postDelayed(ai6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                pm.h3(new zh6(ai6Var, (byte) 2));
                break;
            default:
                bi6 bi6Var2 = ai6Var.d;
                n39 n39Var2 = bi6Var2.O;
                n39Var2.J(0, false, false);
                bi6Var2.n.setAnimation(n39Var2);
                break;
        }
    }
}
