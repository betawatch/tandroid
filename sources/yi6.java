// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ yi6(ej6 ej6Var, Integer num, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                if (!ej6Var.b.isEmpty()) {
                    bm.f3(new yi6(ej6Var, num, b2));
                    break;
                }
                break;
            default:
                ej6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
