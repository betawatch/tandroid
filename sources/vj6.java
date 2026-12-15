// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ vj6(bk6 bk6Var, Integer num, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                if (!bk6Var.b.isEmpty()) {
                    bm.f3(new vj6(bk6Var, num, b2));
                    break;
                }
                break;
            default:
                bk6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
