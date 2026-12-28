// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                    nm.h3(new yj6(ek6Var, num, b2));
                    break;
                }
                break;
            default:
                ek6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
