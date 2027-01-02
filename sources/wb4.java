// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;
    public final /* synthetic */ cc4 c;

    public /* synthetic */ wb4(dc4 dc4Var, cc4 cc4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = cc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cc4 cc4Var = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                dc4Var.n(cc4Var, null);
                cc4Var.f.freeResources();
                break;
            default:
                cc4Var.m = null;
                dc4Var.E0.remove(cc4Var);
                cc4Var.l = true;
                break;
        }
    }
}
