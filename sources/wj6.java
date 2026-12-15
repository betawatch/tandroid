// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ wj6(ck6 ck6Var, Integer num, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                if (!ck6Var.b.isEmpty()) {
                    bm.f3(new wj6(ck6Var, num, b2));
                    break;
                }
                break;
            default:
                ck6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
