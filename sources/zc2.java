// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ zc2(hd2 hd2Var, long j, byte b) {
        this.a = b;
        this.b = hd2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hd2 hd2Var = this.b;
        switch (b) {
            case 0:
                hd2Var.n = j;
                hd2Var.r = true;
                hd2Var.j0();
                break;
            default:
                hd2Var.p0(j);
                break;
        }
    }
}
