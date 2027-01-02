// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg8 b;

    public /* synthetic */ yf8(dg8 dg8Var, byte b) {
        this.a = b;
        this.b = dg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dg8 dg8Var = this.b;
        switch (b) {
            case 0:
                dg8Var.c();
                break;
            default:
                dg8Var.e();
                break;
        }
    }
}
