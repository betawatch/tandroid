// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xr7(is7 is7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = is7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        is7 is7Var = this.b;
        switch (b) {
            case 0:
                is7Var.J = j2;
                is7Var.K = j;
                break;
            default:
                is7Var.i(j2, j);
                break;
        }
    }
}
