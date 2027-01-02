// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc4 b;

    public /* synthetic */ xb4(cc4 cc4Var, byte b) {
        this.a = b;
        this.b = cc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cc4 cc4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cc4Var.m;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = cc4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
