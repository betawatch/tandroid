// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class we9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf9 b;

    public /* synthetic */ we9(cf9 cf9Var, byte b) {
        this.a = b;
        this.b = cf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cf9 cf9Var = this.b;
        switch (b) {
            case 0:
                bf9 bf9Var = cf9Var.a;
                if (bf9Var != null) {
                    bf9Var.F();
                    break;
                }
                break;
            case 1:
                cf9Var.c.a(cf9Var.r);
                af9 af9Var = cf9Var.d;
                af9Var.getClass();
                af9Var.postRunnable(new ze9(af9Var, (byte) 1));
                cf9Var.d = null;
                break;
            default:
                cf9Var.c.q(cf9Var.y);
                break;
        }
    }
}
