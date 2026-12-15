// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ yj6(ek6 ek6Var, Integer num, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                if (!ek6Var.b.isEmpty()) {
                    bm.f3(new yj6(ek6Var, num, b2));
                    break;
                }
                break;
            default:
                ek6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
