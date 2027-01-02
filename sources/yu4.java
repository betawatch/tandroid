// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class yu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv4 b;

    public /* synthetic */ yu4(bv4 bv4Var, byte b) {
        this.a = b;
        this.b = bv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bv4 bv4Var = this.b;
        switch (b) {
            case 0:
                bv4Var.dismiss();
                break;
            default:
                bv4Var.A0();
                break;
        }
    }
}
