// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a18 b;
    public final /* synthetic */ xy c;

    public /* synthetic */ y08(a18 a18Var, xy xyVar, byte b) {
        this.a = b;
        this.b = a18Var;
        this.c = xyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xy xyVar = this.c;
        a18 a18Var = this.b;
        switch (b) {
            case 0:
                a18Var.p(xyVar, true);
                break;
            default:
                a18Var.f.f(new y08(a18Var, xyVar, (byte) 0));
                break;
        }
    }
}
