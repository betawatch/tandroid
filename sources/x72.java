// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f82 b;
    public final /* synthetic */ ew5 c;

    public /* synthetic */ x72(f82 f82Var, ew5 ew5Var, byte b) {
        this.a = b;
        this.b = f82Var;
        this.c = ew5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ew5 ew5Var = this.c;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((pq2) ew5Var).x();
                } catch (Exception unused) {
                }
                cn.g3(new x72(f82Var, ew5Var, (byte) 1));
                break;
            default:
                f82Var.i0(ew5Var);
                break;
        }
    }
}
