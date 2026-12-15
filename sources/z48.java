// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u58 b;
    public final /* synthetic */ qy9 c;

    public /* synthetic */ z48(u58 u58Var, qy9 qy9Var, byte b) {
        this.a = b;
        this.b = u58Var;
        this.c = qy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy9 qy9Var = this.c;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.x0(qy9Var, true);
                break;
            default:
                u58Var.v0(qy9Var);
                break;
        }
    }
}
