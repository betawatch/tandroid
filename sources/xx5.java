// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ xx5(yx5 yx5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = yx5Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        yx5 yx5Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new xx5(yx5Var, z2, z, (byte) 1));
                break;
            default:
                yx5Var.setJoinRequest(z2);
                yx5Var.setJoinToSend(z);
                break;
        }
    }
}
