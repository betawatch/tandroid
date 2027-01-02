// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wx5(yx5 yx5Var, boolean z, byte b) {
        this.a = b;
        this.b = yx5Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        yx5 yx5Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new wx5(yx5Var, z, (byte) 1));
                break;
            default:
                yx5Var.setJoinRequest(z);
                break;
        }
    }
}
