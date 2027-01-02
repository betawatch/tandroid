// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik3 b;

    public /* synthetic */ yi6(ik3 ik3Var, byte b) {
        this.a = b;
        this.b = ik3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ik3 ik3Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new yi6(ik3Var, (byte) 1));
                break;
            default:
                ik3Var.a("CANCELLED");
                break;
        }
    }
}
