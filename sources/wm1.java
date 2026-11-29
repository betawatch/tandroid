// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ wm1(zv1 zv1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.V9(j2, j);
                break;
            default:
                zv1Var.t9(j2, j);
                break;
        }
    }
}
