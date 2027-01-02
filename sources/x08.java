// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a18 b;

    public /* synthetic */ x08(a18 a18Var, byte b) {
        this.a = b;
        this.b = a18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a18 a18Var = this.b;
        switch (b) {
            case 0:
                a18Var.c = null;
                i88 i88Var = a18Var.a;
                if (i88Var != null) {
                    i88Var.O();
                    break;
                }
                break;
            default:
                a18Var.b();
                break;
        }
    }
}
