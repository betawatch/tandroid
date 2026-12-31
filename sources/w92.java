// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga2 b;

    public /* synthetic */ w92(ga2 ga2Var, byte b) {
        this.a = b;
        this.b = ga2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ga2 ga2Var = this.b;
        switch (b) {
            case 0:
                ga2Var.g0 = true;
                ga2Var.p0();
                break;
            case 1:
                ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(ga2Var.d0));
                ga2Var.m0();
                break;
            case 2:
                ga2Var.o0(false);
                break;
            case 3:
                ga2Var.g0 = true;
                if (ga2Var.b.length() > 0) {
                    ga2Var.j0(ga2Var.b.getText().toString());
                }
                ga2Var.p0();
                break;
            case 4:
                ga2Var.m0();
                break;
            default:
                ga2Var.o0(true);
                break;
        }
    }
}
